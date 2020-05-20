/**
 * 
 */
package com.feedback.fba;

import java.text.ParseException;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedback.admin.loginRegistration.RegistrationDto;
import com.feedback.admin.loginRegistration.RegistrationRepository;
import com.feedback.fba.fba.FbaDao;
import com.feedback.fba.fba.FbaDto;
import com.feedback.fba.fba.FbaModel;
import com.feedback.fba.fbaProfile.FbaProfileDTO;
import com.feedback.fba.fbaProfile.FbaProfileDao;
import com.feedback.fba.fbaProfile.FbaProfileModel;
import com.feedback.utils.CommonService;

/**
 * @author bhanupratapsingh
 *
 */
@Service
public class FbaService {

	@Autowired
	FbaProfileDao fbaProfileDoa;

	@Autowired
	FbaDao fbaDao;

	@Autowired
	CommonService commonService;

	@Autowired
	RegistrationRepository registrationRepository;

	public FbaProfileModel activateFbaProfile(boolean fbaActivate, String username) {

		FbaProfileModel fbaProfileModel = null;
		try {
			FbaProfileDTO fbaDto = fbaProfileDoa.findByUserId(username);
			fbaProfileModel = new FbaProfileModel();
			if (fbaDto == null) {
				fbaDto = new FbaProfileDTO();
				fbaDto.setStatus(fbaActivate);
				fbaDto.setUserId(username);
				fbaDto.setFbaUrl(username);
				fbaProfileDoa.save(fbaDto);
			} else {
				fbaDto.setStatus(fbaActivate);
				fbaProfileDoa.save(fbaDto);
			}
			fbaProfileModel = fbaProfileDetail(username);
			fbaProfileModel.setFbaProfileActiveOrNot(!fbaActivate);
			return fbaProfileModel;
		} catch (Exception e) {
			System.out.println(e);
			return null;
		}
	}

	public FbaProfileModel fbaProfileDetail(String username) throws Exception {
		try {
			FbaProfileDTO fbaProfileDTO = fbaProfileDoa.findByUserId(username);
			FbaProfileModel fbaProfileModel = null;
			List<String> commentList = new LinkedList<String>();
			List<FbaDto> fbaDtoList = fbaDao.findByUserIdRequest(username);
			for (FbaDto fbaDto : fbaDtoList) {
				commentList.add(fbaDto.getComment());
			}

			RegistrationDto registrationDto = registrationRepository.findByUserId(username);
			fbaProfileModel = intializeFbaModelFromDTO(username, fbaProfileDTO, fbaProfileModel, commentList,
					fbaDtoList.size(), registrationDto.getAboutMe());
			return fbaProfileModel;
		} catch (Exception e) {
			return null;
		}

	}

	private FbaProfileModel intializeFbaModelFromDTO(String username, FbaProfileDTO fbaProfileDTO,
			FbaProfileModel fbaProfileModel, List<String> commentList, int totalResponse, String aboutMe)
			throws Exception {
		if (fbaProfileDTO != null) {
			fbaProfileModel = new FbaProfileModel();
			fbaProfileModel.setFbaUrl(fbaProfileDTO.getFbaUrl());
			fbaProfileModel.setFba_given_to_others(fbaProfileDTO.getFba_given_to_others());
			fbaProfileModel.setFbaProfileActiveOrNot(!fbaProfileDTO.isStatus());
			fbaProfileModel.setFbaProfilePic(fbaProfileDTO.getFbaProfilePic());
			fbaProfileModel.setFbaRate(fbaProfileDTO.getFbaRate());
			fbaProfileModel.setComments(commentList);
			fbaProfileModel.setTotalResponse(totalResponse);
			fbaProfileModel.setAbout(aboutMe);
		}
		return fbaProfileModel;
	}

	FbaDto checkUserResponseExistForRequestUser(String userIdRequest, String userIdResponse) throws ParseException {
		String date = commonService.dateMinusWithMonths(3);
		FbaDto fbaDto = fbaDao.findByuserIdRequestAnduserIdResponse(userIdRequest, userIdResponse, date);
		return fbaDto;
	}

	public FbaProfileDTO findByUserId(String userId) throws HibernateException, Exception {
		return fbaProfileDoa.findByUserId(userId);
	}

	public boolean saveFba(FbaModel fbaModel, String userIdResponse) {
		try {
			FbaDto fbaDto = new FbaDto();
			fbaDto.setQ1(fbaModel.getQ1());
			fbaDto.setQ2(fbaModel.getQ2());
			fbaDto.setQ3(fbaModel.getQ3());
			fbaDto.setQ4(fbaModel.getQ4());
			fbaDto.setQ5(fbaModel.getQ5());
			fbaDto.setQ6(fbaModel.getQ6());
			fbaDto.setQ7(fbaModel.getQ7());
			fbaDto.setQ8(fbaModel.getQ8());
			fbaDto.setQ9(fbaModel.getQ9());
			fbaDto.setQ10(fbaModel.getQ10());
			fbaDto.setComment(fbaModel.getComment());
			fbaDto.setUserIdRequest(fbaModel.getUserIdRequest());
			fbaDto.setUserIdResponse(userIdResponse);
			fbaDto.setResponseDate(commonService.getDateFormat().format(new Date()));
			fbaDao.save(fbaDto);
			List<FbaDto> FbaDtoList = fbaDao.findByUserIdRequest(fbaModel.getUserIdRequest());
			FbaProfileDTO fbaProfileDtoUserIdRequest = fbaProfileDoa.findByUserId(fbaModel.getUserIdRequest());
			float rate = 0.0f;
			float finalRate = 0.0f;
			if (fbaProfileDtoUserIdRequest != null) {
				for (FbaDto fbaDto2 : FbaDtoList) {
					rate = rateCalculate(fbaDto2);
					
					finalRate = finalRate + rate;
				}
				finalRate = finalRate / FbaDtoList.size();
				fbaProfileDtoUserIdRequest.setFbaRate(Math.round(finalRate));
				fbaProfileDoa.save(fbaProfileDtoUserIdRequest);
			}
			FbaProfileDTO fbaProfileDtoUserIdResponse = fbaProfileDoa.findByUserId(userIdResponse);
			if (fbaProfileDtoUserIdResponse != null) {
				fbaProfileDtoUserIdResponse
						.setFba_given_to_others(fbaProfileDtoUserIdResponse.getFba_given_to_others() + 1);
				fbaProfileDoa.save(fbaProfileDtoUserIdResponse);
			}
			return true;
		} catch (Exception e) {
			System.out.println(e);
			return false;
		}

	}

	public float rateCalculate(FbaDto fbaDto2) {
		float rate;
		int division = 10;
		rate = 0;
		if (fbaDto2.getQ1() == 0) {
			division = division - 1;
		}
		if (fbaDto2.getQ2() == 0) {
			division = division - 1;
		}
		if (fbaDto2.getQ3() == 0) {
			division = division - 1;
		}
		if (fbaDto2.getQ4() == 0) {
			division = division - 1;
		}
		if (fbaDto2.getQ5() == 0) {
			division = division - 1;
		}
		if (fbaDto2.getQ6() == 0) {
			division = division - 1;
		}
		if (fbaDto2.getQ7() == 0) {
			division = division - 1;
		}
		if (fbaDto2.getQ8() == 0) {
			division = division - 1;
		}
		if (fbaDto2.getQ9() == 0) {
			division = division - 1;
		}
		if (fbaDto2.getQ10() == 0) {
			division = division - 1;
		}

		rate = +fbaDto2.getQ1() + fbaDto2.getQ2() + fbaDto2.getQ3() + fbaDto2.getQ4() + fbaDto2.getQ5()
				+ fbaDto2.getQ6() + fbaDto2.getQ7() + fbaDto2.getQ8() + fbaDto2.getQ9() + fbaDto2.getQ10();

		if(division!=0) {
			rate = rate / division;
		}
		return rate;
	}

}
