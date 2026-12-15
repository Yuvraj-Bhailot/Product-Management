package com.productmanagement.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrdersDto {

	private Integer orderId;
	private LocalDateTime orderDate;
	private Double totalAmount;
	private UUID userId;
	private AddressDto address;
	private List<OrderItemsDto> items;

}