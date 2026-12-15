package com.productmanagement.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import com.productmanagement.entity.Cart;
import com.productmanagement.entity.Users;

import jakarta.persistence.LockModeType;

public interface CartRepository extends JpaRepository<Cart, Integer>{

	Optional<Cart> findByUser(Users user);
	
	@Lock(LockModeType.PESSIMISTIC_WRITE)
	Optional<Cart> findWithLockByUser(Users user);
	
}
