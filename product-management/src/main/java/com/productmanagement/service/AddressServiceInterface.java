package com.productmanagement.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.productmanagement.dto.AddressDto;

public interface AddressServiceInterface {

	public ResponseEntity<Void> saveAddress(AddressDto addressDto, String email);
	public ResponseEntity<List<AddressDto>> findAllAddress(String email);
	
}
