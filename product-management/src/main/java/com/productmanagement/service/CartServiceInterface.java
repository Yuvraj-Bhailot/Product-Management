package com.productmanagement.service;

import java.util.UUID;

import org.springframework.http.ResponseEntity;

import com.productmanagement.dto.CartDto;
import com.productmanagement.dto.CartItemDto;

public interface CartServiceInterface {

	public ResponseEntity<Void> addToCart(CartItemDto cartItemDto, String email);
	public ResponseEntity<Void> updateCartItem(CartItemDto cartItemDto, String email);
	public ResponseEntity<Void> removeCartItem(UUID productId, String email);
	public ResponseEntity<CartDto> findCart(String email);
	
}
