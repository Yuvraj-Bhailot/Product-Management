package com.productmanagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.productmanagement.entity.Address;
import com.productmanagement.entity.Users;

public interface AddressRepository extends JpaRepository<Address, Integer>{

	List<Address> findByUser(Users user);
	
}
