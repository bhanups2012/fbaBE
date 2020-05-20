package com.feedback.fba.fbaProfile;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FbaProfileDao extends CrudRepository<FbaProfileDTO, Long> {
	
	
	
	

	@Query("from FbaProfileDTO u WHERE u.userId = ?1 ")
	FbaProfileDTO findByUserId(String userId);
}
