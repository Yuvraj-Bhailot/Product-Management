package com.productmanagement.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import com.productmanagement.entity.Inventory;

import jakarta.persistence.LockModeType;

public interface InventoryRepository extends JpaRepository<Inventory, Integer>{

	Optional<Inventory> findByProductProductId(UUID productId);

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	Optional<Inventory> findWithLockByProductProductId(UUID productId);
	
}
