package com.productmanagement.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.productmanagement.entity.Users;

public interface UsersRepository extends JpaRepository<Users, UUID>{

	Optional<Users> findByEmail(String email);
	boolean existsByEmail(String email);
	
}
