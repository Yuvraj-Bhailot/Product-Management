package com.productmanagement.dto;

import java.util.UUID;

import com.productmanagement.entity.Roles;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsersDto {

	private UUID userId;
	@NotBlank
	private String userName;
	@NotBlank
	@Email
	private String email;
	@NotBlank
	@Size(min = 6, max = 20)
	private String password;
	private Roles roleName;
	private Boolean enabled;
	
}