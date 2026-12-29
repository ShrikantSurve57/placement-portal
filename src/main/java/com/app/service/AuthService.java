package com.app.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.app.dto.RegisterRequest;
import com.app.entity.User;
import com.app.enums.Role;
import com.app.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	
	public void register(RegisterRequest req) {
		//registered user can not be a admin
		if(req.role() == Role.ADMIN) {
			throw new ResponseStatusException(HttpStatus.FORBIDDEN);//no self-made admin 
		}
		
		//one account per email
		if(userRepository.existsByEmail(req.email())) {
			throw new ResponseStatusException(HttpStatus.CONFLICT);
		}
		
		User user= User.builder()
				.name(req.name())
				.email(req.email())
				.password(passwordEncoder.encode(req.password()))
				.role(req.role())
				.build();
		userRepository.save(user);    //insert
	}
}
