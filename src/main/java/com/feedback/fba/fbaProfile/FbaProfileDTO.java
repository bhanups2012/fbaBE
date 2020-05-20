package com.feedback.fba.fbaProfile;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "m_fba_profile")
public class FbaProfileDTO implements Serializable {

	private static final long serialVersionUID = 269442246182700712L;

	@Id
	@GeneratedValue
	@Column(name = "id", insertable = false, updatable = false)
	private int id = 0;

	@Column(name = "user_id", insertable = true, updatable = true)
	private String userId = null;

	@Column(name = "fba_rate", insertable = true, updatable = true)
	private int fbaRate = 0;

	@Column(name = "fbaGivenToOthers", insertable = true, updatable = true)
	private int fba_given_to_others = 0;

	@Column(name = "fba_url", insertable = true, updatable = true)
	private String fbaUrl = null;

	@Column(name = "fba_profile_pic", insertable = true, updatable = true)
	private String fbaProfilePic = null;

	@Column(name = "fba_profile_status", insertable = true, updatable = true)
	private boolean status = false;

	public int getFbaRate() {
		return fbaRate;
	}

	public void setFbaRate(int fbaRate) {
		this.fbaRate = fbaRate;
	}

	public int getFba_given_to_others() {
		return fba_given_to_others;
	}

	public void setFba_given_to_others(int fba_given_to_others) {
		this.fba_given_to_others = fba_given_to_others;
	}

	public String getFbaUrl() {
		return fbaUrl;
	}

	public void setFbaUrl(String fbaUrl) {
		this.fbaUrl = fbaUrl;
	}

	public String getFbaProfilePic() {
		return fbaProfilePic;
	}

	public void setFbaProfilePic(String fbaProfilePic) {
		this.fbaProfilePic = fbaProfilePic;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public boolean isStatus() {
		return status;
	}

	public void setStatus(boolean status) {
		this.status = status;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

}
