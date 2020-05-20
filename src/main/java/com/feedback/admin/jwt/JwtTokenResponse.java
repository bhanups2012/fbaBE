package com.feedback.admin.jwt;

import java.io.Serializable;

public class JwtTokenResponse implements Serializable {

	private static final long serialVersionUID = 8317676219297719109L;

	private final String token;
	private final JwtUserDetails jwtUserDetails;

	public JwtTokenResponse(String token, JwtUserDetails jwtUserDetails) {
		this.token = token;
		this.jwtUserDetails = jwtUserDetails;
	}

	public JwtUserDetails getJwtUserDetails() {
		return jwtUserDetails;
	}

	public String getToken() {
		return this.token;
	}

}