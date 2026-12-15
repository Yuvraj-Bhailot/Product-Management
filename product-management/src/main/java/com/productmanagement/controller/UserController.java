package com.productmanagement.controller;

import java.security.Principal;
import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.productmanagement.dto.UsersDto;
import com.productmanagement.entity.Roles;
import com.productmanagement.service.UserServiceInterface;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@SecurityRequirement(name = "basicAuth")
public class UserController {

	private final UserServiceInterface userServiceInterface;

	@Operation(operationId = "registerUser", summary = "Register User", description = "This api is use to register new user, role is always USER")
	@ApiResponses(value = { @ApiResponse(responseCode = "201", description = "User Registered"),
			@ApiResponse(responseCode = "400", description = "Bad Request") })
	@PostMapping("/registerUser")
	public ResponseEntity<Void> registerUser(@Valid @RequestBody UsersDto userDto) {
		return userServiceInterface.saveUser(userDto, Roles.USER);
	}

	@Operation(operationId = "saveUser", summary = "Create User", description = "This api is use to save user with any role, only SUPER_ADMIN can use it")
	@ApiResponses(value = { @ApiResponse(responseCode = "201", description = "User Created"),
			@ApiResponse(responseCode = "400", description = "Bad Request") })
	@PostMapping("/saveUser")
	public ResponseEntity<Void> saveUser(@Valid @RequestBody UsersDto userDto) {
		return userServiceInterface.saveUser(userDto, userDto.getRoleName());
	}

	@Operation(operationId = "findAllUser", summary = "Fetch User", description = "This api is use to fetch all user")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "User fetched") })
	@GetMapping("/findAllUser")
	public ResponseEntity<List<UsersDto>> findAllUser() {
		return userServiceInterface.findAllUser();
	}

	@Operation(operationId = "findAllRole", summary = "Fetch Role", description = "This api is use to fetch all role")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Role fetched") })
	@GetMapping("/findAllRole")
	public ResponseEntity<List<Roles>> findAllRole() {
		return userServiceInterface.findAllRole();
	}

	@Operation(operationId = "updateUserStatus", summary = "Enable or disable user", description = "This api is use to enable or disable user")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "User Status Updated"),
			@ApiResponse(responseCode = "400", description = "Bad Request"),
			@ApiResponse(responseCode = "404", description = "User Not Found") })
	@PutMapping("/updateUserStatus")
	public ResponseEntity<Void> updateUserStatus(@RequestParam("userId") UUID userId,
			@RequestParam("enabled") boolean enabled, Principal principal) {
		return userServiceInterface.updateUserStatus(userId, enabled, principal.getName());
	}

	@Operation(operationId = "assignRole", summary = "Assign role", description = "This api is use to assign role to user")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Role Assigned"),
			@ApiResponse(responseCode = "400", description = "Bad Request"),
			@ApiResponse(responseCode = "404", description = "User Not Found") })
	@PutMapping("/assignRole")
	public ResponseEntity<Void> assignRole(@RequestParam("userId") UUID userId,
			@RequestParam("roleName") Roles roleName, Principal principal) {
		return userServiceInterface.assignRole(userId, roleName, principal.getName());
	}

}
