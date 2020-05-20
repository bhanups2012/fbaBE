package com.feedback.fba.fbaProfile;

import java.io.Serializable;
import java.util.List;

public final class FbaProfileModel implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private boolean fbaProfileActiveOrNot = false;
	private int fbaRate = 0;
	private int fba_given_to_others = 0;
	private String fbaUrl = null;
	private String fbaProfilePic = null;
	private int totalResponse = 0;
	private List<String> comments = null;
	private String about = null;

	public boolean isFbaProfileActiveOrNot() {
		return fbaProfileActiveOrNot;
	}

	public int getTotalResponse() {
		return totalResponse;
	}

	public void setTotalResponse(int totalResponse) {
		this.totalResponse = totalResponse;
	}

	public List<String> getComments() {
		return comments;
	}

	public void setComments(List<String> comments) {
		this.comments = comments;
	}

	public String getAbout() {
		return about;
	}

	public void setAbout(String about) {
		this.about = about;
	}

	public void setFbaProfileActiveOrNot(boolean fbaProfileActiveOrNot) {
		this.fbaProfileActiveOrNot = fbaProfileActiveOrNot;
	}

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

}
