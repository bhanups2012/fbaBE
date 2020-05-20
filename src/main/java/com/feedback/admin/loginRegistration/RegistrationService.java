/**
 * 
 */
package com.feedback.admin.loginRegistration;

import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedback.fba.FbaService;
import com.feedback.utils.CommonService;
import com.feedback.utils.Constants;
import com.feedback.utils.email.EmailTemplate;

/**
 * @author BhANu Ps KUsHWah
 * @created 14/Apr/2017
 */
@Service
public class RegistrationService {

	@Autowired
	RegistrationRepository loginRegRepo;
	
	@Autowired
	FbaService fbaService;

	@Autowired
	CommonService commonService;
	
	void save(RegistrationModel registrationForm) {

		RegistrationDto registrationDto = new RegistrationDto();
		// uperDBLogic superDBLogic = new SuperDBLogic();
		try {
			// registrationDto.setfName(registrationForm.getfName());
			registrationDto.setFname(registrationForm.getFname());
			registrationDto.setUserId(registrationForm.getUserId());
			registrationDto.setPassword(registrationForm.getPassword());
			/* registrationDto.setPhone_no(registrationForm.getPhoneNo()); */
			registrationDto.setEmail(registrationForm.getGmail());
			registrationDto.setUserType(Constants.ADMIN);
			registrationDto.setCreated_date(new Date());
			registrationDto.setStatus(true);
			loginRegRepo.save(registrationDto);
			fbaService.activateFbaProfile(true, registrationForm.getUserId());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public RegistrationDto findByEmailAndUserId(String userId, String gmail) throws HibernateException, Exception {
		return loginRegRepo.findByEmailAndUserId(userId, gmail);
	}

	public RegistrationDto findByEmail(String gmail) throws HibernateException, Exception {
		return loginRegRepo.findByEmail(gmail);
	}

	/*
	 * public boolean userContactNoCheck(RegistrationModel registrationForm) throws
	 * HibernateException, Exception { SuperDBLogic superDBLogic = new
	 * SuperDBLogic(); StringBuilder userContactNoQuery = new StringBuilder();
	 * userContactNoQuery.append("SELECT phone_no FROM m_user WHERE phone_no = '"
	 * +registrationForm.getPhoneNo()+"'" + " && status ='1' "); List exitsData =
	 * superDBLogic.selectByNativeQuery(userContactNoQuery.toString());
	 * if(exitsData.size()!=0) { return true; } return false; }
	 */

	public boolean validation(RegistrationModel registrationForm, Map<String, String> responseMsg)
			throws HibernateException, Exception {
		RegistrationDto registrationDto = loginRegRepo.findByUserId(registrationForm.getUserId());
		boolean userExitsFlag = false;
		if (registrationDto != null) {
			responseMsg.put("userIdExist", "User Id already Exits");
			userExitsFlag = true;
		}

		RegistrationDto registrationDto1 = loginRegRepo.findByEmail(registrationForm.getGmail());
		if (registrationDto1 != null) {
			userExitsFlag = true;
			responseMsg.put("userExist", "Gmail address is already Exits");
		}
		return userExitsFlag;
	}
//
//	public JsonObject validation(RegistrationModel registrationForm, JsonObject jsonObject) {
//		if (CommonService.emptyCheck(registrationForm.getName())) {
//			if (!registrationForm.getName().matches("^[a-zA-Z.\\s]*$")) {
//				jsonObject.addProperty("First name should Character only", "2");
//			}
//		} else {
//			jsonObject.addProperty("First name should not be empty", "2");
//		}
//
//		if (registrationForm.getName() != null && !registrationForm.getName().matches("^[a-zA-Z.\\s]*$")) {
//			jsonObject.addProperty("Last name should Character only", "2");
//		}
//
//		if (CommonService.emptyCheck(registrationForm.getGmail())) {
//			if (!registrationForm.getGmail().matches("^[a-zA-Z0-9_.-]+@[a-zA-Z0-9-]+.[a-zA-Z0-9-.]+$")) {
//				jsonObject.addProperty("Email is not valid", "2");
//			} else if (!CommonService.isGmailAddress(registrationForm.getGmail())) {
//				jsonObject.addProperty("Email is not valid", "2");
//			}
//		} else {
//			jsonObject.addProperty("Email should not be empty", "2");
//		}
//
//		if (CommonService.emptyCheck(registrationForm.getUserId())) {
//			if (StringUtils.containsWhitespace(registrationForm.getName())) {
//				jsonObject.addProperty("Username should not contain space Ex (bhanu pratap) is not valid", "2");
//			}
//		} else {
//			jsonObject.addProperty("Username should not be empty", "2");
//		}
//
//		if (CommonService.emptyCheck(registrationForm.getPassword())) {
//			if (StringUtils.containsWhitespace(registrationForm.getPassword())) {
//				jsonObject.addProperty("Password should not contain space Ex (bhanu pratap) is not valid", "2");
//			}
//		} else {
//			jsonObject.addProperty("Password should not be empty", "2");
//		}
//
//		/*
//		 * if (CommonService.emptyCheck(registrationForm.getPhoneNo())) { if
//		 * (!registrationForm.getPhoneNo().matches("[0-9 ]*")) {
//		 * jsonObject.addProperty("Phone Number is not valid", "2"); } } else {
//		 * jsonObject.addProperty("Phone Number should not be empty", "2"); }
//		 */
//		return jsonObject;
//	}

	public RegistrationModel updateProfile(RegistrationModel registrationModel, String username) {
		try {
			RegistrationDto registrationDto = loginRegRepo.findByUserId(username);
			if (registrationDto != null) {
				registrationModel.setAboutMe(registrationDto.getAboutMe());
				registrationModel.setContactNo(registrationDto.getContactNo());
				registrationModel.setFname(registrationDto.getFname());
				registrationModel.setGender(registrationDto.getGender());
				registrationModel.setGmail(registrationDto.getEmail());
				registrationModel.setLname(registrationDto.getLname());
				registrationDto.setUserId(username);
			}
			return registrationModel;
		} catch (Exception e) {
			return null;
		}

	}

	public boolean generateForgetPasswordForMail(String password, String gmail, String templateEmailPasswordPath) {

		EmailTemplate template = null;
		try {
			template = EmailTemplate.getIncetance(templateEmailPasswordPath);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Map<String, String> replacements = new HashMap<String, String>();
		replacements.put("password", password);
		String message = template.getTemplate(replacements);
		commonService.sendMail(gmail, "FBA Password Recovery", message);
		return false;
	}

}
