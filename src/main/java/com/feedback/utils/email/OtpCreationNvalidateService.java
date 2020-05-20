package com.feedback.utils.email;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedback.utils.CommonService;
import com.feedback.utils.Constants;

/**
 * @author bhanu-sys
 */

@Service
public class OtpCreationNvalidateService {
	@Autowired
	public OtpService otpService;

	@Autowired
	CommonService commonService;

	public Boolean generateOtpForMail(String name, String sendTo, String path) throws Exception {
		boolean success = true;
		String subject = Constants.FBA_OTP_VERIFICATION;
		int otp = otpService.generateOTP(sendTo);
		EmailTemplate template = EmailTemplate.getIncetance(path);
		Map<String, String> replacements = new HashMap<String, String>();
		replacements.put("user", name);
		replacements.put("otpnum", String.valueOf(otp));
		String message = template.getTemplate(replacements);
		success = commonService.sendMail(sendTo, subject, message);
		return success;
	}

	public boolean validateOtp(final int otpnum, String name) {
		boolean success = false;
		if (otpnum >= 0) {
			int serverOtp = otpService.getOtp(name);
			if (serverOtp > 0) {
				if (otpnum == serverOtp) {
					otpService.clearOTP(name);
					success = true;
					return (success);
				} else {
					return success;
				}
			} else {
				return success;
			}
		} else {
			return success;
		}
	}

}