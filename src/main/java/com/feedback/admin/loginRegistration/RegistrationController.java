/**
 * 
 */
package com.feedback.admin.loginRegistration;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.feedback.admin.jwt.EncodeDecodeService;
import com.feedback.admin.jwt.JwtTokenUtil;
import com.feedback.utils.CommonService;
import com.feedback.utils.Constants;
import com.feedback.utils.ResponseProperties;
import com.feedback.utils.email.EmailTemplate;
import com.feedback.utils.email.OtpCreationNvalidateService;

/**
 * @author Bhanu Ps KUsHWah
 * @created 14/Apr/2017
 */
@RestController
@CrossOrigin(origins = { "${corss.origin}" })
public class RegistrationController {
	@Autowired
	RegistrationService registrationService;

	@Autowired
	OtpCreationNvalidateService creationNvalidateService;

	@Autowired
	CommonService commonService;

	@Autowired
	private JwtTokenUtil jwtTokenUtil;

	/**
	 * This is first step for Registration. This action will verify gmail and
	 * generate otp and then send an otp to register mail ID and send response as
	 * success.
	 * 
	 * @param registrationForm
	 * @param request
	 * @param response
	 * @return
	 * @throws HibernateException
	 * @throws Exception
	 */
	@RequestMapping(value = "${account.registration}", method = RequestMethod.POST)
	public ResponseEntity<?> registerStep1(@RequestBody RegistrationModel registrationForm, HttpServletRequest request,
			HttpServletResponse response) throws HibernateException, Exception {
		Map<String, String> responseMsg = new HashMap<String, String>();
		registrationForm.setUserId(EncodeDecodeService.getInstance().encrypt(registrationForm.getUserId()));
		registrationForm.setPassword(EncodeDecodeService.getInstance().encrypt(registrationForm.getPassword()));
		if (registrationService.validation(registrationForm, responseMsg)) {
			return ResponseEntity.status(ResponseProperties.validationErrorCode).body(responseMsg);
		}

		if (creationNvalidateService.generateOtpForMail(registrationForm.getFname(), registrationForm.getGmail(),
				Constants.TEMPLATE_EMAIL_FILE_PATH)) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
		responseMsg.put("success", ResponseProperties.success);
		return ResponseEntity.status(HttpStatus.OK).body(responseMsg);
	}

	
	/**
	 * This is second step where generate otp will be verified and process for save
	 * user data.
	 * 
	 * @param registrationForm
	 * @param request
	 * @param response
	 * @return
	 * @throws HibernateException
	 * @throws Exception
	 */
	@RequestMapping(value = "${account.otpVerify}", method = RequestMethod.POST)
	public ResponseEntity<?> verifyOtp(@RequestBody RegistrationModel registrationForm, HttpServletRequest request,
			HttpServletResponse response) throws HibernateException, Exception {

		Map<String, String> responseMsg = new HashMap<String, String>();

		boolean optStatus = creationNvalidateService.validateOtp(Integer.parseInt(registrationForm.getOtp()),
				registrationForm.getGmail());
		if (optStatus && registrationForm.getFname() == null) {
			return ResponseEntity.status(HttpStatus.OK).build();
		}
		if (optStatus) {
			registrationForm.setUserId(EncodeDecodeService.getInstance().encrypt(registrationForm.getUserId()));
			registrationForm.setPassword(EncodeDecodeService.getInstance().encrypt(registrationForm.getPassword()));
			registrationService.save(registrationForm);

			EmailTemplate template = EmailTemplate.getIncetance(Constants.TEMPLATE_EMAIL_SUCCESS_FILE_PATH);
			Map<String, String> replacements = new HashMap<String, String>();
			replacements.put("user", registrationForm.getFname());
			String message = template.getTemplate(replacements);
			commonService.sendMail(registrationForm.getGmail(), "Registration Done successfully.", message);
			responseMsg.put("success", ResponseProperties.success);
			return ResponseEntity.status(HttpStatus.OK).body(responseMsg);
		}
		return ResponseEntity.status(ResponseProperties.validationErrorCode).build();
	}

	/**
	 * Update the user profile for activate the FBA. After activate user can see
	 * FB-profile
	 * 
	 * @param fbaModel
	 * @param request
	 * @param response
	 * @return
	 * @throws HibernateException
	 * @throws Exception
	 */
	@RequestMapping(value = "${account.registration}", method = RequestMethod.PUT)
	public ResponseEntity<?> updateProfile(@RequestBody RegistrationModel registrationModel, HttpServletRequest request,
			HttpServletResponse response) throws HibernateException, Exception {
		String username = jwtTokenUtil.getUserFromToken(request);

		if (registrationService.updateProfile(registrationModel, username) != null) {
			Map<String, String> responseMsg = new HashMap<String, String>();
			responseMsg.put("updateProfile", "success");
			return ResponseEntity.status(HttpStatus.OK).body(responseMsg);
		} else {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	@RequestMapping(value = "${account.forgetPassword}", method = RequestMethod.POST)
	public ResponseEntity<?> userVerifyAndForgetPassword(@RequestBody RegistrationModel registrationModel,
			HttpServletRequest request, HttpServletResponse response) throws HibernateException, Exception {
		RegistrationDto registrationDto = registrationService.findByEmail(registrationModel.getGmail());
		Map<String,String> forgetPasswordResponse = new HashMap<String,String>();
		if (registrationDto == null) {
			forgetPasswordResponse.put("error", registrationModel.getGmail()+" is not register with FBA account");
			return ResponseEntity.status(HttpStatus.ACCEPTED).body(forgetPasswordResponse);
		}

		if (registrationService.generateForgetPasswordForMail(
				EncodeDecodeService.getInstance().decrypt(registrationDto.getPassword()), registrationModel.getGmail(),
				Constants.TEMPLATE_EMAIL_PASSWORD_PATH)) {
			forgetPasswordResponse.put("error", " Error while sending mail to : "+registrationModel.getGmail());
			return ResponseEntity.status(HttpStatus.ACCEPTED).body(forgetPasswordResponse);
		}
		forgetPasswordResponse.put("success", "we have forward the password to "+registrationModel.getGmail()+". Please check the Gmail");
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(forgetPasswordResponse);
	}

}
