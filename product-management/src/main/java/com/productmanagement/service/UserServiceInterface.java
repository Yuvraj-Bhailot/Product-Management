package com.productmanagement.service;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;

import com.productmanagement.dto.UsersDto;
import com.productmanagement.entity.Roles;

public interface UserServiceInterface {

	public ResponseEntity<Void> saveUser(UsersDto userDto, Roles roleName);
	public ResponseEntity<List<UsersDto>> findAllUser();
	public ResponseEntity<List<Roles>> findAllRole();
	public ResponseEntity<Void> updateUserStatus(UUID userId, boolean enabled, String currentEmail);
	public ResponseEntity<Void> assignRole(UUID userId, Roles roleName, String currentEmail);
	
}
