package com.feedback.admin.loginRegistration;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * @author BhANu Ps KUsHWah
 *
 */

@Entity
@Table(name = "m_user")
public class RegistrationDto implements Serializable {

	private static final long serialVersionUID = 269442246182700712L;

	@Id
	@GeneratedValue
	@Column(name = "id", insertable = false, updatable = false)
	private int id = 0;

	@Column(name = "fname", insertable = true, updatable = true)
	private String fname = null;

	@Column(name = "lname", insertable = true, updatable = true)
	private String lname = null;

	@Column(name = "contact_no", insertable = true, updatable = true)
	private int contactNo = 0;

	@Column(name = "gender", insertable = true, updatable = true)
	private String gender = null;

	@Column(name = "about_me", insertable = true, updatable = true)
	private String aboutMe = null;

	@Column(name = "user_type", insertable = true, updatable = true)
	private String userType = null;

	@Column(name = "user_id", insertable = true, updatable = true)
	private String userId = null;

	@Column(name = "password", insertable = true, updatable = true)
	private String password = null;

	@Column(name = "email", insertable = true, updatable = true)
	private String email = null;

	@Column(name = "created_date", insertable = true, updatable = true)
	private Date created_date = null;

	@Column(name = "updated_date", insertable = true, updatable = true)
	private Date updated_date = null;

	@Column(name = "status", insertable = true, updatable = true)
	private boolean status = false;

	public boolean isStatus() {
		return status;
	}

	public void setStatus(boolean status) {
		this.status = status;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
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

	public String getAboutMe() {
		return aboutMe;
	}

	public void setAboutMe(String aboutMe) {
		this.aboutMe = aboutMe;
	}

	public String getUserType() {
		return userType;
	}

	public void setUserType(String userType) {
		this.userType = userType;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Date getCreated_date() {
		return created_date;
	}

	public void setCreated_date(Date created_date) {
		this.created_date = created_date;
	}

	public Date getUpdated_date() {
		return updated_date;
	}

	public void setUpdated_date(Date updated_date) {
		this.updated_date = updated_date;
	}

}
