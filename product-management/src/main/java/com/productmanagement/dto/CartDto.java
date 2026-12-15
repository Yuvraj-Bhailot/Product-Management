package com.productmanagement.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CartDto {

	private Integer cartId;
	private List<CartItemDto> items;
	
}
