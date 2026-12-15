package com.productmanagement.serviceimpl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.productmanagement.dto.OrdersDto;
import com.productmanagement.entity.Address;
import com.productmanagement.entity.Cart;
import com.productmanagement.entity.CartItem;
import com.productmanagement.entity.Inventory;
import com.productmanagement.entity.OrderItem;
import com.productmanagement.entity.Orders;
import com.productmanagement.entity.Products;
import com.productmanagement.entity.Users;
import com.productmanagement.exception.BadRequestException;
import com.productmanagement.exception.InsufficientInventoryException;
import com.productmanagement.exception.ResourceNotFoundException;
import com.productmanagement.repository.AddressRepository;
import com.productmanagement.repository.CartItemRepository;
import com.productmanagement.repository.CartRepository;
import com.productmanagement.repository.InventoryRepository;
import com.productmanagement.repository.OrdersRepository;
import com.productmanagement.repository.UsersRepository;
import com.productmanagement.service.OrderServiceInterface;
import com.productmanagement.util.ProductManagementMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService implements OrderServiceInterface{

	private final ProductManagementMapper productManagementMapper;
	private final OrdersRepository ordersRepository;
	private final CartRepository cartRepository;
	private final CartItemRepository cartItemRepository;
	private final InventoryRepository inventoryRepository;
	private final AddressRepository addressRepository;
	private final UsersRepository usersRepository;

	// validates the whole cart, reduces the inventory, saves the order and empties the cart in one transaction
	// any failure rolls everything back
	@Override
	@Transactional
	public ResponseEntity<OrdersDto> checkout(Integer addressId, String email) {
		Users user = usersRepository.findByEmail(email)
				.orElseThrow(() -> new ResourceNotFoundException("User not found"));
		Address address = addressRepository.findById(addressId)
				.filter(found -> found.getUser().getUserId().equals(user.getUserId()))
				.orElseThrow(() -> new ResourceNotFoundException("Address not found with id " + addressId));
		Cart cart = cartRepository.findWithLockByUser(user)
				.filter(found -> !found.getItems().isEmpty())
				.orElseThrow(() -> new BadRequestException("Cart is empty"));

		Orders order = new Orders();
		order.setUser(user);
		order.setAddress(address);
		order.setOrderDate(LocalDateTime.now());
		BigDecimal total = BigDecimal.ZERO;
		List<String> errors = new ArrayList<String>();

		// rows are locked in product id order to avoid deadlocks between two checkouts
		List<CartItem> cartItems = cart.getItems();
		for (CartItem cartItem : cartItems) {
			Products product = cartItem.getProduct();
			Inventory inventory = inventoryRepository.findWithLockByProductProductId(product.getProductId()).orElse(null);
			int available = inventory == null ? 0 : inventory.getQuantity();
			if (!product.isEnabled()) {
				errors.add(product.getProductName() + " is not available");
			} else if (available < cartItem.getQuantity()) {
				errors.add(product.getProductName() + " has only " + available + " in stock");
			} else {
				inventory.setQuantity(available - cartItem.getQuantity());

				OrderItem orderItem = new OrderItem();
				orderItem.setOrder(order);
				orderItem.setProduct(product);
				orderItem.setQuantity(cartItem.getQuantity());
				orderItem.setPrice(product.getPrice());
				order.getItems().add(orderItem);
				total = total.add(BigDecimal.valueOf(product.getPrice()).multiply(BigDecimal.valueOf(cartItem.getQuantity())));
			}
		}
		if (!errors.isEmpty()) {
			throw new InsufficientInventoryException("Cart validation failed", errors);
		}

		order.setTotalAmount(total.setScale(2, RoundingMode.HALF_UP).doubleValue());
		ordersRepository.save(order);
		List<CartItem> purchasedItems = new ArrayList<CartItem>(cart.getItems());
		cart.getItems().clear();
		cartItemRepository.deleteAll(purchasedItems);
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "Order Placed Successfully");
		return ResponseEntity.status(HttpStatus.CREATED).headers(headers).body(productManagementMapper.convertOrderToDto(order));
	}

	@Override
	@Transactional(readOnly = true)
	public ResponseEntity<List<OrdersDto>> findAllOrder() {
		List<OrdersDto> orderList = ordersRepository.findAll().stream()
				.map(productManagementMapper::convertOrderToDto).toList();
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "All Order Fetched Successfully");
		return ResponseEntity.status(HttpStatus.OK).headers(headers).body(orderList);
	}

}
