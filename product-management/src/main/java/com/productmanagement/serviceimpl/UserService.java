package com.productmanagement.serviceimpl;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.productmanagement.dto.UsersDto;
import com.productmanagement.entity.Roles;
import com.productmanagement.entity.Users;
import com.productmanagement.exception.BadRequestException;
import com.productmanagement.exception.ResourceNotFoundException;
import com.productmanagement.repository.UsersRepository;
import com.productmanagement.service.UserServiceInterface;
import com.productmanagement.util.ProductManagementMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService implements UserServiceInterface{

	private final ProductManagementMapper productManagementMapper;
	private final UsersRepository usersRepository;
	private final PasswordEncoder passwordEncoder;

	@Override
	public ResponseEntity<Void> saveUser(UsersDto userDto, Roles roleName) {
		if (roleName == null) {
			throw new BadRequestException("roleName is required");
		}
		if (usersRepository.existsByEmail(userDto.getEmail())) {
			throw new BadRequestException("Email is already registered");
		}
		Users user = new Users();
		user.setUserName(userDto.getUserName());
		user.setEmail(userDto.getEmail());
		user.setPassword(passwordEncoder.encode(userDto.getPassword()));
		user.setRole(roleName);
		usersRepository.save(user);
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "User Saved Successfully");
		return ResponseEntity.status(HttpStatus.CREATED).headers(headers).build();
	}

	@Override
	public ResponseEntity<List<UsersDto>> findAllUser() {
		List<UsersDto> userList = usersRepository.findAll().stream().map(this::convertToDto).toList();
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "All User Fetched Successfully");
		return ResponseEntity.status(HttpStatus.OK).headers(headers).body(userList);
	}

	@Override
	public ResponseEntity<List<Roles>> findAllRole() {
		List<Roles> roleList = Arrays.asList(Roles.values());
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "All Role Fetched Successfully");
		return ResponseEntity.status(HttpStatus.OK).headers(headers).body(roleList);
	}

	@Override
	@Transactional
	public ResponseEntity<Void> updateUserStatus(UUID userId, boolean enabled, String currentEmail) {
		Users user = findOtherUser(userId, currentEmail);
		user.setEnabled(enabled);
		usersRepository.save(user);
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "User Status Updated Successfully");
		return ResponseEntity.status(HttpStatus.OK).headers(headers).build();
	}

	@Override
	@Transactional
	public ResponseEntity<Void> assignRole(UUID userId, Roles roleName, String currentEmail) {
		Users user = findOtherUser(userId, currentEmail);
		user.setRole(roleName);
		usersRepository.save(user);
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "Role Assigned Successfully");
		return ResponseEntity.status(HttpStatus.OK).headers(headers).build();
	}

	private UsersDto convertToDto(Users user) {
		UsersDto userDto = productManagementMapper.convertUserToDto(user);
		userDto.setPassword(null);
		userDto.setRoleName(user.getRole());
		userDto.setEnabled(user.isEnabled());
		return userDto;
	}

	private Users findOtherUser(UUID userId, String currentEmail) {
		Users user = usersRepository.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with id " + userId));
		if (user.getEmail().equals(currentEmail)) {
			throw new BadRequestException("You cannot change your own role or status");
		}
		return user;
	}

}
