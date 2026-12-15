package com.productmanagement.dto;

import java.util.UUID;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductsDto {

	private UUID productId;
	@NotBlank
	private String productName;
	private String description;
	@NotNull
	private Double price;
	@NotNull
	private Integer categoryId;
	private String categoryName;
	@Min(0)
	private Integer quantity;
	private Boolean enabled;
	
}