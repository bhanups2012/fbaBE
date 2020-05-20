/**
 * 
 */
package com.feedback.fba.analysis;

import java.text.ParseException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.feedback.admin.jwt.JwtTokenUtil;
import com.feedback.utils.CommonService;

/**
 * @author bhanu pratap singh
 * @since 30/04/2020
 *
 */

@RestController
@CrossOrigin(origins = { "${corss.origin}" })
public class Analysis {

	@Autowired
	private JwtTokenUtil jwtTokenUtil;

	@Autowired
	CommonService commonService;

	@Autowired
	AnalysisService analysisService;

	/**
	 * This API for get Dashboard data feedback form FB-profile
	 * 
	 * @param request
	 * @param response
	 * @return
	 * @throws ParseException
	 * @throws HibernateException
	 * @throws Exception
	 */
	@RequestMapping(value = "${fba.dashboard}", method = RequestMethod.GET)
	public ResponseEntity<?> fbaProfileActivateDeactivate(HttpServletRequest request, HttpServletResponse response)
			throws ParseException {
		String username = jwtTokenUtil.getUserFromToken(request);
		Map<String, Map> dashboardResponse = new HashMap<String, Map>();
		dashboardResponse = analysisService.getDashBoardData(username, dashboardResponse);
		if (dashboardResponse.size() != 0) {
			return ResponseEntity.status(HttpStatus.OK).body(dashboardResponse);
		} else {
			return ResponseEntity.status(HttpStatus.ACCEPTED).build();
		}
	}

}
