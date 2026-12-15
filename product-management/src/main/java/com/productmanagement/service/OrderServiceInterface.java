package com.productmanagement.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.productmanagement.dto.OrdersDto;

public interface OrderServiceInterface {

	public ResponseEntity<OrdersDto> checkout(Integer addressId, String email);
	public ResponseEntity<List<OrdersDto>> findAllOrder();
	
}
