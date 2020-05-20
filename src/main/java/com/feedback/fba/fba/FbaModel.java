package com.feedback.fba.fba;

import java.io.Serializable;

public final class FbaModel implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String userIdRequest = null;
	private String userIdResponse = null;
	private String gmail = null;
	private String otp = null;

	private int q1 = 0;
	private int q2 = 0;
	private int q3 = 0;
	private int q4 = 0;
	private int q5 = 0;
	private int q6 = 0;
	private int q7 = 0;
	private int q8 = 0;
	private int q9 = 0;
	private int q10 = 0;
	private String comment = null;

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public String getOtp() {
		return otp;
	}

	public void setOtp(String otp) {
		this.otp = otp;
	}

	public String getUserIdRequest() {
		return userIdRequest;
	}

	public void setUserIdRequest(String userIdRequest) {
		this.userIdRequest = userIdRequest;
	}

	public String getUserIdResponse() {
		return userIdResponse;
	}

	public void setUserIdResponse(String userIdResponse) {
		this.userIdResponse = userIdResponse;
	}

	public int getQ1() {
		return q1;
	}

	public void setQ1(int q1) {
		this.q1 = q1;
	}

	public int getQ2() {
		return q2;
	}

	public void setQ2(int q2) {
		this.q2 = q2;
	}

	public int getQ3() {
		return q3;
	}

	public void setQ3(int q3) {
		this.q3 = q3;
	}

	public int getQ4() {
		return q4;
	}

	public void setQ4(int q4) {
		this.q4 = q4;
	}

	public int getQ5() {
		return q5;
	}

	public void setQ5(int q5) {
		this.q5 = q5;
	}

	public int getQ6() {
		return q6;
	}

	public void setQ6(int q6) {
		this.q6 = q6;
	}

	public int getQ7() {
		return q7;
	}

	public void setQ7(int q7) {
		this.q7 = q7;
	}

	public int getQ8() {
		return q8;
	}

	public void setQ8(int q8) {
		this.q8 = q8;
	}

	public int getQ9() {
		return q9;
	}

	public void setQ9(int q9) {
		this.q9 = q9;
	}

	public int getQ10() {
		return q10;
	}

	public void setQ10(int q10) {
		this.q10 = q10;
	}

	public String getGmail() {
		return gmail;
	}

	public void setGmail(String gmail) {
		this.gmail = gmail;
	}

}
