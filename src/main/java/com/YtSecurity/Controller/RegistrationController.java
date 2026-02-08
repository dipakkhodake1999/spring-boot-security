package com.YtSecurity.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.YtSecurity.model.Users;
import com.YtSecurity.repo.UserRepository;

@RestController
public class RegistrationController {
	@Autowired
	UserRepository userRepository;

	@Autowired
	PasswordEncoder encoder;

	
	@PostMapping("/register/users")
	public Users createUser(@RequestBody Users users) {

		users.setPassword(encoder.encode(users.getPassword()));
		return userRepository.save(users);
	}

}
