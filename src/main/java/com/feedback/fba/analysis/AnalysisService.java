/**
 * 
 */
package com.feedback.fba.analysis;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedback.fba.FbaService;
import com.feedback.fba.fba.FbaDao;
import com.feedback.fba.fba.FbaDto;
import com.feedback.fba.fbaProfile.FbaProfileDao;
import com.feedback.utils.CommonService;

/**
 * @author bhanupratapsingh
 *
 */
@Service
public class AnalysisService {

	@Autowired
	FbaProfileDao fbaProfileDoa;

	@Autowired
	FbaDao fbaDao;

	@Autowired
	CommonService commonService;

	@Autowired
	FbaService fbaService;

	private SimpleDateFormat sdfr = new SimpleDateFormat("yyyy-MM-dd");

	public Map<String, Map> getDashBoardData(String userId, Map<String, Map> dashboardResponse) throws ParseException {
		Map<String, int[]> questionWiseRating = new LinkedHashMap<String, int[]>();
		List<FbaDto> FbaDtoList = fbaDao.findByUserIdRequest(userId);
		float[] avgOfPerQuetionRate = new float[10];
		int[] divideByTotolResponseExcludingNotAware = new int[10];
		if (FbaDtoList != null && FbaDtoList.size() != 0) {
			for (int i = 0; i < FbaDtoList.size(); i++) {
				quetionBarCalculation(avgOfPerQuetionRate, divideByTotolResponseExcludingNotAware,
						FbaDtoList.get(i).getQ1(), 0);
				quetionBarCalculation(avgOfPerQuetionRate, divideByTotolResponseExcludingNotAware,
						FbaDtoList.get(i).getQ2(), 1);
				quetionBarCalculation(avgOfPerQuetionRate, divideByTotolResponseExcludingNotAware,
						FbaDtoList.get(i).getQ3(), 2);
				quetionBarCalculation(avgOfPerQuetionRate, divideByTotolResponseExcludingNotAware,
						FbaDtoList.get(i).getQ4(), 3);
				quetionBarCalculation(avgOfPerQuetionRate, divideByTotolResponseExcludingNotAware,
						FbaDtoList.get(i).getQ5(), 4);
				quetionBarCalculation(avgOfPerQuetionRate, divideByTotolResponseExcludingNotAware,
						FbaDtoList.get(i).getQ6(), 5);
				quetionBarCalculation(avgOfPerQuetionRate, divideByTotolResponseExcludingNotAware,
						FbaDtoList.get(i).getQ7(), 6);
				quetionBarCalculation(avgOfPerQuetionRate, divideByTotolResponseExcludingNotAware,
						FbaDtoList.get(i).getQ8(), 7);
				quetionBarCalculation(avgOfPerQuetionRate, divideByTotolResponseExcludingNotAware,
						FbaDtoList.get(i).getQ9(), 8);
				quetionBarCalculation(avgOfPerQuetionRate, divideByTotolResponseExcludingNotAware,
						FbaDtoList.get(i).getQ10(), 9);
			}
		}
		for (int i = 0; i < avgOfPerQuetionRate.length; i++) {
			avgOfPerQuetionRate[i] = avgOfPerQuetionRate[i] / divideByTotolResponseExcludingNotAware[i];
			divideByTotolResponseExcludingNotAware[i] = (int) Math.round(avgOfPerQuetionRate[i]);
		}
		questionWiseRating.put("questionRating", divideByTotolResponseExcludingNotAware);
		Map<String, Integer> ratingWithMonths = new LinkedHashMap<String, Integer>();
		float rate, prevRate = 0;
		for (int i = 5; i >= 0; i--) {
			rate = 0;
			String date1 = commonService.dateMinusWithMonths(i);
			String date2 = commonService.dateMinusWithMonths(i + 1);
			LinkedList<FbaDto> fbaDto = fbaDao.findByuserIdRequestAndCreateDate(userId, date1, date2);
			for (FbaDto fbaDto2 : fbaDto) {
				rate = rate + fbaService.rateCalculate(fbaDto2);
			}

			if (rate == 0.0) {
				rate = prevRate;
			} else {
				rate = rate / fbaDto.size();
			}
			prevRate = rate;
			String monthName = commonService.getMonthForInt(sdfr.parse(date1).getMonth());
			ratingWithMonths.put(monthName, (int) Math.round(rate));
		}
		dashboardResponse.put("ratingWithMonths", ratingWithMonths);
		dashboardResponse.put("ratingOfQuestion", questionWiseRating);
		return dashboardResponse;
	}

	private void quetionBarCalculation(float[] avgOfPerQuetionRate, int[] divideByTotolResponseExcludingNotAware,
			int questionValue, int index) {
		if (questionValue != 0) {
			avgOfPerQuetionRate[index] = avgOfPerQuetionRate[index] + questionValue;
			divideByTotolResponseExcludingNotAware[index] = divideByTotolResponseExcludingNotAware[index] + 1;
		} else {
			divideByTotolResponseExcludingNotAware[index] = divideByTotolResponseExcludingNotAware[index] - 1;
		}
	}
}
