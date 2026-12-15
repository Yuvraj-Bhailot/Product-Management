package com.productmanagement.serviceimpl;

import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.productmanagement.dto.AddressDto;
import com.productmanagement.entity.Address;
import com.productmanagement.entity.Users;
import com.productmanagement.exception.ResourceNotFoundException;
import com.productmanagement.repository.AddressRepository;
import com.productmanagement.repository.UsersRepository;
import com.productmanagement.service.AddressServiceInterface;
import com.productmanagement.util.ProductManagementMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AddressService implements AddressServiceInterface{

	private final ProductManagementMapper productManagementMapper;
	private final AddressRepository addressRepository;
	private final UsersRepository usersRepository;

	@Override
	public ResponseEntity<Void> saveAddress(AddressDto addressDto, String email) {
		Users user = findUser(email);
		Address address = productManagementMapper.convertAddressDtoToEntity(addressDto);
		address.setAddressId(null);
		address.setUser(user);
		addressRepository.save(address);
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "Address Saved Successfully");
		return ResponseEntity.status(HttpStatus.CREATED).headers(headers).build();
	}

	@Override
	public ResponseEntity<List<AddressDto>> findAllAddress(String email) {
		Users user = findUser(email);
		List<AddressDto> addressList = addressRepository.findByUser(user).stream()
				.map(productManagementMapper::convertAddressToDto).toList();
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "All Address Fetched Successfully");
		return ResponseEntity.status(HttpStatus.OK).headers(headers).body(addressList);
	}

	private Users findUser(String email) {
		return usersRepository.findByEmail(email)
				.orElseThrow(() -> new ResourceNotFoundException("User not found"));
	}

}
