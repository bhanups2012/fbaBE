package com.feedback.fba.fba;

import java.util.LinkedList;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FbaDao extends CrudRepository<FbaDto, Long> {

	@Query("from FbaDto u WHERE u.userIdRequest = ?1 and u.userIdResponse = ?2 and responseDate>= ?3")
	FbaDto findByuserIdRequestAnduserIdResponse(String userIdRequest, String userIdResponse, String responseDate);

	@Query("from FbaDto u WHERE u.userIdRequest = ?1 ")
	List<FbaDto> findByUserIdRequest(String userIdRequest);

	@Query("from FbaDto u WHERE u.userIdRequest = ?1 and response_date<= ?2 and response_date>=?3")
	LinkedList<FbaDto> findByuserIdRequestAndCreateDate(String userId, String date, String date2);
}
