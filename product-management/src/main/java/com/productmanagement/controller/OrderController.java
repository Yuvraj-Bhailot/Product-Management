package com.productmanagement.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.productmanagement.dto.OrdersDto;
import com.productmanagement.service.OrderServiceInterface;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@SecurityRequirement(name = "basicAuth")
public class OrderController {

	private final OrderServiceInterface orderServiceInterface;

	@Operation(operationId = "checkout", summary = "Checkout", description = "This api is use to validate cart and place order, it fails if inventory is not enough")
	@ApiResponses(value = { @ApiResponse(responseCode = "201", description = "Order Placed"),
			@ApiResponse(responseCode = "400", description = "Cart Is Empty"),
			@ApiResponse(responseCode = "404", description = "Address Not Found"),
			@ApiResponse(responseCode = "409", description = "Inventory Not Enough") })
	@PostMapping("/checkout")
	public ResponseEntity<OrdersDto> checkout(@RequestParam("addressId") Integer addressId, Principal principal) {
		return orderServiceInterface.checkout(addressId, principal.getName());
	}

	@Operation(operationId = "findAllOrder", summary = "Fetch Order", description = "This api is use to fetch all order")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Order Fetched") })
	@GetMapping("/findAllOrder")
	public ResponseEntity<List<OrdersDto>> findAllOrder() {
		return orderServiceInterface.findAllOrder();
	}

}
