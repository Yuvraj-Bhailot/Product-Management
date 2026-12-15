package com.productmanagement.controller;

import java.security.Principal;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.productmanagement.dto.CartDto;
import com.productmanagement.dto.CartItemDto;
import com.productmanagement.service.CartServiceInterface;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@SecurityRequirement(name = "basicAuth")
public class CartController {

	private final CartServiceInterface cartServiceInterface;

	@Operation(operationId = "addToCart", summary = "Add to cart", description = "This api is use to add product to cart, quantity is added to the existing one")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Product Added"),
			@ApiResponse(responseCode = "400", description = "Bad Request"),
			@ApiResponse(responseCode = "404", description = "Product Not Found") })
	@PostMapping("/addToCart")
	public ResponseEntity<Void> addToCart(@Valid @RequestBody CartItemDto cartItemDto, Principal principal) {
		return cartServiceInterface.addToCart(cartItemDto, principal.getName());
	}

	@Operation(operationId = "updateCartItem", summary = "Update cart item", description = "This api is use to set quantity of product in cart")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Cart Updated"),
			@ApiResponse(responseCode = "404", description = "Product Not In Cart") })
	@PutMapping("/updateCartItem")
	public ResponseEntity<Void> updateCartItem(@Valid @RequestBody CartItemDto cartItemDto, Principal principal) {
		return cartServiceInterface.updateCartItem(cartItemDto, principal.getName());
	}

	@Operation(operationId = "removeCartItem", summary = "Remove cart item", description = "This api is use to remove product from cart")
	@ApiResponses(value = { @ApiResponse(responseCode = "204", description = "Product Removed"),
			@ApiResponse(responseCode = "404", description = "Product Not In Cart") })
	@DeleteMapping("/removeCartItem")
	public ResponseEntity<Void> removeCartItem(@RequestParam("productId") UUID productId, Principal principal) {
		return cartServiceInterface.removeCartItem(productId, principal.getName());
	}

	@Operation(operationId = "findCart", summary = "Fetch cart", description = "This api is use to fetch cart of logged in user")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Cart Fetched") })
	@GetMapping("/findCart")
	public ResponseEntity<CartDto> findCart(Principal principal) {
		return cartServiceInterface.findCart(principal.getName());
	}

}
