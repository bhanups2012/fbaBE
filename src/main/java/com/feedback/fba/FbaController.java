/**
 * 
 */
package com.feedback.fba;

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

import com.feedback.admin.jwt.JwtTokenUtil;
import com.feedback.admin.loginRegistration.RegistrationDto;
import com.feedback.admin.loginRegistration.RegistrationService;
import com.feedback.fba.fba.FbaDto;
import com.feedback.fba.fba.FbaModel;
import com.feedback.fba.fbaProfile.FbaProfileDTO;
import com.feedback.fba.fbaProfile.FbaProfileModel;
import com.feedback.utils.CommonService;
import com.feedback.utils.Constants;
import com.feedback.utils.ResponseProperties;
import com.feedback.utils.email.OtpCreationNvalidateService;

/**
 * @author bhanu pratap singh
 * @since 30/04/2020
 *
 */

@RestController
@CrossOrigin(origins = { "${corss.origin}" })
public class FbaController {

	@Autowired
	FbaService fbaSerice;

	@Autowired
	private JwtTokenUtil jwtTokenUtil;

	@Autowired
	RegistrationService registrationService;

	@Autowired
	OtpCreationNvalidateService creationNvalidateService;

	@Autowired
	CommonService commonService;

	/**
	 * This is for activate & Deactivate the FBA. After activate user can see
	 * feedback form FB-profile
	 * 
	 * @param fbaProfileModel
	 * @param request
	 * @param response
	 * @return
	 * @throws HibernateException
	 * @throws Exception
	 */
	@RequestMapping(value = "${fba.fbaProfile}", method = RequestMethod.POST)
	public ResponseEntity<?> fbaProfileActivateDeactivate(@RequestBody FbaProfileModel fbaProfileModel,
			HttpServletRequest request, HttpServletResponse response) throws HibernateException, Exception {
		String username = jwtTokenUtil.getUserFromToken(request);
		fbaProfileModel = fbaSerice.activateFbaProfile(fbaProfileModel.isFbaProfileActiveOrNot(), username);
		if (fbaProfileModel != null) {
			Map<String, FbaProfileModel> responseMsg = new HashMap<String, FbaProfileModel>();
			responseMsg.put(Constants.FBA_PROFILE, fbaProfileModel);
			return ResponseEntity.status(HttpStatus.OK).body(responseMsg);
		} else {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	/**
	 * This will return the either FBA-Profile is or not for the user. FB-profile.
	 * 
	 * @param request
	 * @param response
	 * @return
	 * @throws HibernateException
	 * @throws Exception
	 */
	@RequestMapping(value = "${fba.fbaProfile}", method = RequestMethod.GET)
	public ResponseEntity<?> getFbaProfile(HttpServletRequest request, HttpServletResponse response)
			throws HibernateException, Exception {
		String username = jwtTokenUtil.getUserFromToken(request);
		FbaProfileModel fbaProfileModel = fbaSerice.fbaProfileDetail(username);
		Map<String, FbaProfileModel> responseMsg = new HashMap<String, FbaProfileModel>();
		responseMsg.put(Constants.FBA_PROFILE, fbaProfileModel);
		return ResponseEntity.status(HttpStatus.OK).body(responseMsg);
	}

	/**
	 * This method will verify user before submitting request feedback.
	 * 
	 * @param fbaModel
	 * @param request
	 * @param response
	 * @return
	 * @throws HibernateException
	 * @throws Exception
	 */
	@RequestMapping(value = "${account.userVerify}", method = RequestMethod.POST)
	public ResponseEntity<?> userVerifyAndForgetPassword(@RequestBody FbaModel fbaModel, HttpServletRequest request,
			HttpServletResponse response) throws HibernateException, Exception {

		Map<String, String> result = new HashMap<String, String>();

		FbaProfileDTO fbaProfileDTO = fbaSerice.findByUserId(fbaModel.getUserIdRequest());
		if (!fbaProfileDTO.isStatus()) {
			result.put(Constants.ERROR, Constants.USER_SET_DEACTIVATE_PROFILE);
			return ResponseEntity.status(ResponseProperties.validationErrorCode).body(result);
		}

		RegistrationDto registrationDto = registrationService.findByEmail(fbaModel.getGmail());
		if (registrationDto == null) {
			result.put(Constants.ERROR, Constants.FIND_EMAIL_AND_USER_ERROR);
			return ResponseEntity.status(ResponseProperties.validationErrorCode).body(result);
		}

		if (registrationDto.getUserId().equalsIgnoreCase(fbaModel.getUserIdRequest())) {
			result.put(Constants.ERROR, Constants.RES_AND_REQ_USER_ID_SAME);
			return ResponseEntity.status(ResponseProperties.validationErrorCode).body(result);
		}

		FbaDto userResponseExistForRequestUser = fbaSerice
				.checkUserResponseExistForRequestUser(fbaModel.getUserIdRequest(), registrationDto.getUserId());
		if (userResponseExistForRequestUser != null) {
			result.put(Constants.ERROR,
					Constants.CHECK_REQ_USER_AND_RES_USER_ERROR + userResponseExistForRequestUser.getResponseDate()
							+ " You can submit again after : "
							+ commonService.datePlusWithMonths(userResponseExistForRequestUser.getResponseDate(), 3)
							+ ". You can submit feedback once in 3 month");
			return ResponseEntity.status(ResponseProperties.validationErrorCode).body(result);
		}

		if (!creationNvalidateService.generateOtpForMail(registrationDto.getFname(), fbaModel.getGmail(),
				Constants.USER_VERIFY_OTP_EMAIL)) {
			result.put(Constants.SUCCESS, "OTP shared for verification");
			return ResponseEntity.status(HttpStatus.OK).body(result);
		}
		return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).build();

	}

	/**
	 * This method will submit of feedback response.
	 * 
	 * @param fbaModel
	 * @param request
	 * @param response
	 * @return
	 * @throws HibernateException
	 * @throws Exception
	 */
	@RequestMapping(value = "${fba.postFba}", method = RequestMethod.POST)
	public ResponseEntity<?> postFba(@RequestBody FbaModel fbaModel, HttpServletRequest request,
			HttpServletResponse response) throws HibernateException, Exception {

		Map<String, String> result = new HashMap<String, String>();

		FbaProfileDTO fbaProfileDTO = fbaSerice.findByUserId(fbaModel.getUserIdRequest());
		if (fbaProfileDTO != null && !fbaProfileDTO.isStatus()) {
			return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).build();
		}

		RegistrationDto registrationDto = registrationService.findByEmail(fbaModel.getGmail());
		if (registrationDto == null) {
			return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).build();
		}

		if (registrationDto.getUserId().equalsIgnoreCase(fbaModel.getUserIdRequest())) {
			result.put(Constants.ERROR, Constants.RES_AND_REQ_USER_ID_SAME);
			return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).build();
		}

		FbaDto userResponseExistForRequestUser = fbaSerice
				.checkUserResponseExistForRequestUser(fbaModel.getUserIdRequest(), registrationDto.getUserId());
		if (userResponseExistForRequestUser != null) {
			return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).build();
		}

		if (fbaSerice.saveFba(fbaModel,registrationDto.getUserId())) {
			result.put(Constants.SUCCESS, Constants.SUCCESS);
			return ResponseEntity.status(HttpStatus.OK).body(result);
		}
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();

	}

}

