package com.feedback.fba.fba;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "m_fba")
public class FbaDto implements Serializable {

	private static final long serialVersionUID = 269442246182700712L;

	@Id
	@GeneratedValue
	@Column(name = "id", insertable = false, updatable = false)
	private int id = 0;

	@Column(name = "user_id_request", insertable = true, updatable = true)
	private String userIdRequest = null;

	@Column(name = "user_id_response", insertable = true, updatable = true)
	private String userIdResponse = null;

	@Column(name = "q1", insertable = true, updatable = true)
	private int q1 = 0;

	@Column(name = "q2", insertable = true, updatable = true)
	private int q2 = 0;

	@Column(name = "q3", insertable = true, updatable = true)
	private int q3 = 0;

	@Column(name = "q4", insertable = true, updatable = true)
	private int q4 = 0;

	@Column(name = "q5", insertable = true, updatable = true)
	private int q5 = 0;

	@Column(name = "q6", insertable = true, updatable = true)
	private int q6 = 0;

	@Column(name = "q7", insertable = true, updatable = true)
	private int q7 = 0;

	@Column(name = "q8", insertable = true, updatable = true)
	private int q8 = 0;

	@Column(name = "q9", insertable = true, updatable = true)
	private int q9 = 0;

	@Column(name = "q10", insertable = true, updatable = true)
	private int q10 = 0;

	@Column(name = "comment", insertable = true, updatable = true)
	private String comment = null;

	@Column(name = "response_date", insertable = true, updatable = true)
	private String responseDate = null;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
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

	public String getResponseDate() {
		return responseDate;
	}

	public void setResponseDate(String responseDate) {
		this.responseDate = responseDate;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

}
