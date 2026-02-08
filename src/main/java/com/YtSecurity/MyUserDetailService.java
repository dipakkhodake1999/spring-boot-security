package com.YtSecurity;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.YtSecurity.model.Users;
import com.YtSecurity.repo.UserRepository;

@Service
public class MyUserDetailService implements UserDetailsService {
	@Autowired
	private UserRepository repository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Optional<Users> users = repository.findByUsername(username);
		if (users.isPresent()) {
			var userObj = users.get();
			return User.builder().username(userObj.getUsername()).password(userObj.getPassword())
					.roles(userObj.getRole()).build();
		} else {
			throw new UsernameNotFoundException(username);
		}

	}

}
