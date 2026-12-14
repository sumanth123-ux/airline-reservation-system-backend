package com.airline.airline_management_system.repository;

import java.util.Optional;


import org.springframework.data.jpa.repository.JpaRepository;
import com.airline.airline_management_system.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

	boolean existsByEmail(String email);
//	User findByEmailAndPassword(String email, String password);
	Optional<User> findByEmail(String email);
}

