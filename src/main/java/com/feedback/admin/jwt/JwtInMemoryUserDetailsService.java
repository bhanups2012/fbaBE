package com.feedback.admin.jwt;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.feedback.admin.loginRegistration.RegistrationRepository;
import com.feedback.admin.loginRegistration.RegistrationDto;

@Service
public class JwtInMemoryUserDetailsService implements UserDetailsService {

	@Autowired
	RegistrationRepository loginComponent;

	@Autowired
	PasswordEncoder passwordEncoder;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

		JwtUserDetails findFirst = null;
		RegistrationDto dto = loginComponent.findByUserId(username);

		if (dto == null) {
			throw new UsernameNotFoundException(String.format("USER_NOT_FOUND '%s'.", username));
		} else {
			try {
				findFirst = new JwtUserDetails(Long.valueOf(dto.getId()),dto.getUserId(),
						passwordEncoder.encode(dto.getPassword()), dto.getUserType(), dto.getFname());
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

		return findFirst;
	}

}
