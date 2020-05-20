package com.feedback.admin.loginRegistration;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository	
public interface RegistrationRepository extends CrudRepository<RegistrationDto, Long> {

	
	
	
	@Query("from RegistrationDto u WHERE u.userId = ?1 AND u.password=?2 AND u.status !='0'")
	RegistrationDto credentailValidate(String userId, String password);

	@Query("from RegistrationDto u WHERE u.userId = ?1 AND u.status !='0'")
	RegistrationDto findByUserId(String userId);
	
	@Query("FROM RegistrationDto u WHERE u.email = ?1 AND u.status ='1'")
	RegistrationDto findByEmail(String email);
	
	@Query("FROM RegistrationDto u WHERE u.userId = ?1 AND u.email = ?1 AND u.status ='1'")
	RegistrationDto findByEmailAndUserId(String userId, String email);
	

}
