package com.productmanagement.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderItemsDto {

	@NotNull
	private Integer orderItemId;
	@Min(1)
	private int quantity;
	private Double price;
	private ProductsDto productDto;
	
}
