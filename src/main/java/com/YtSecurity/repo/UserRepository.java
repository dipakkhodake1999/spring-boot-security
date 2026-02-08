package com.YtSecurity.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.YtSecurity.model.Users;

public interface UserRepository extends JpaRepository<Users, Integer> {
	Optional<Users> findByUsername(String username);

}
