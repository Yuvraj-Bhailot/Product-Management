package com.productmanagement.dto;

import java.util.UUID;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CartItemDto {

	@NotNull
	private UUID productId;
	private String productName;
	private Double price;
	@NotNull
	@Min(1)
	private Integer quantity;
	
}
