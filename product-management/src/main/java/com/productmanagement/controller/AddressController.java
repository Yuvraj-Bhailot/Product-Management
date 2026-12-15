package com.productmanagement.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.productmanagement.dto.AddressDto;
import com.productmanagement.service.AddressServiceInterface;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@SecurityRequirement(name = "basicAuth")
public class AddressController {

	private final AddressServiceInterface addressServiceInterface;

	@Operation(operationId = "saveAddress", summary = "Add address", description = "This api is use for saving address of logged in user")
	@ApiResponses(value = { @ApiResponse(responseCode = "201", description = "Address Saved") })
	@PostMapping("/saveAddress")
	public ResponseEntity<Void> saveAddress(@Valid @RequestBody AddressDto addressDto, Principal principal) {
		return addressServiceInterface.saveAddress(addressDto, principal.getName());
	}

	@Operation(operationId = "findAllAddress", summary = "Fetch address", description = "This api is use to fetch all address of logged in user")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Address Found") })
	@GetMapping("/findAllAddress")
	public ResponseEntity<List<AddressDto>> findAllAddress(Principal principal) {
		return addressServiceInterface.findAllAddress(principal.getName());
	}

}
