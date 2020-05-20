/**
 * 
 */
package com.feedback.admin.loginRegistration;

import java.io.Serializable;
import java.util.Map;

/**
 * @author BhANu Ps KUsHWah
 * @created 14/Apr/2017
 */
public final class RegistrationModel implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String fname = null;
	private String lname = null;
	private int contactNo = 0;
	private String gender = null;
	private String gmail = null;
	private String userId = null;
	private String password = null;
	private String aboutMe = null;
	private String otp = null;

	public String getAboutMe() {
		return aboutMe;
	}

	public void setAboutMe(String aboutMe) {
		this.aboutMe = aboutMe;
	}

	public String getFname() {
		return fname;
	}

	public void setFname(String fname) {
		this.fname = fname;
	}

	public String getLname() {
		return lname;
	}

	public void setLname(String lname) {
		this.lname = lname;
	}

	public int getContactNo() {
		return contactNo;
	}

	public void setContactNo(int contactNo) {
		this.contactNo = contactNo;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public void setGmail(String gmail) {
		this.gmail = gmail;
	}

	public void setOtp(String otp) {
		this.otp = otp;
	}

	public RegistrationModel() {

	}

	public String getOtp() {
		return otp;
	}

	public String getGmail() {
		return gmail;
	}

	public String getUserId() {
		return userId;
	}

	public String getPassword() {
		return password;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public void setPassword(String password) {
		this.password = password;
	}

}
