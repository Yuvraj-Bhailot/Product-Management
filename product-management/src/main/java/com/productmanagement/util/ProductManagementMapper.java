package com.productmanagement.util;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.productmanagement.dto.AddressDto;
import com.productmanagement.dto.CartDto;
import com.productmanagement.dto.CartItemDto;
import com.productmanagement.dto.CategoryDto;
import com.productmanagement.dto.OrderItemsDto;
import com.productmanagement.dto.OrdersDto;
import com.productmanagement.dto.ProductsDto;
import com.productmanagement.dto.UsersDto;
import com.productmanagement.entity.Address;
import com.productmanagement.entity.Cart;
import com.productmanagement.entity.CartItem;
import com.productmanagement.entity.Category;
import com.productmanagement.entity.OrderItem;
import com.productmanagement.entity.Orders;
import com.productmanagement.entity.Products;
import com.productmanagement.entity.Users;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ProductManagementMapper {

	private final ModelMapper modelMapper;

	public Address convertAddressDtoToEntity(AddressDto addressDto) {
		return modelMapper.map(addressDto, Address.class);
	}

	public AddressDto convertAddressToDto(Address address) {
		return modelMapper.map(address, AddressDto.class);
	}

	public CategoryDto convertCategoryToDto(Category category) {
		return modelMapper.map(category, CategoryDto.class);
	}

	public UsersDto convertUserToDto(Users user) {
		return modelMapper.map(user, UsersDto.class);
	}

	public ProductsDto convertProductToDto(Products product, int quantity) {
		return modelMapper.map(product, ProductsDto.class);
	}

	public CartDto convertCartToDto(Cart cart) {
		CartDto cartDto = new CartDto();
		cartDto.setCartId(cart.getCartId());
		cartDto.setItems(
				cart.getItems().stream()
			    .map(item -> convertItemToDto(item))
			    .toList()
				);
		return modelMapper.map(cart, CartDto.class);
	}

	CartItemDto convertItemToDto(CartItem cartItem) {
		CartItemDto itemDto = new CartItemDto();
		itemDto.setProductId(cartItem.getProduct().getProductId());
		itemDto.setProductName(cartItem.getProduct().getProductName());
		itemDto.setPrice(cartItem.getProduct().getPrice());
		itemDto.setQuantity(cartItem.getQuantity());
		return itemDto;
	}

	public OrdersDto convertOrderToDto(Orders order) {
		OrdersDto dto = new OrdersDto();
		dto.setOrderId(order.getOrderId());
		dto.setOrderDate(order.getOrderDate());
		dto.setTotalAmount(order.getTotalAmount());
		dto.setUserId(order.getUser().getUserId());
		dto.setAddress(convertAddressToDto(order.getAddress()));
		dto.setItems(
				order.getItems()
				.stream().map(item -> convertOrderItemToDto(item))
				.toList()
				);
		return dto;
	}
	
	OrderItemsDto convertOrderItemToDto(OrderItem orderItem) {
		OrderItemsDto itemsDto = new OrderItemsDto();
		itemsDto.setOrderItemId(orderItem.getOrderItemId());
		itemsDto.setQuantity(orderItem.getQuantity());
		itemsDto.setPrice(orderItem.getPrice());
		itemsDto.setProductDto(
				convertProductToDto(orderItem.getProduct())
				);
		return itemsDto;
	}
	
	public ProductsDto convertProductToDto(Products product) {
		ProductsDto dto = new ProductsDto();
		dto.setProductId(product.getProductId());
		dto.setProductName(product.getProductName());
		dto.setDescription(product.getDescription());
		dto.setPrice(product.getPrice());
		dto.setCategoryId(product.getCategory().getCategoryId());
		dto.setCategoryName(product.getCategory().getCategoryName());
		return dto;
	}
}