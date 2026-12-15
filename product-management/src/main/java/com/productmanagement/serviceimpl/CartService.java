package com.productmanagement.serviceimpl;

import java.util.UUID;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.productmanagement.dto.CartDto;
import com.productmanagement.dto.CartItemDto;
import com.productmanagement.entity.Cart;
import com.productmanagement.entity.CartItem;
import com.productmanagement.entity.Products;
import com.productmanagement.entity.Users;
import com.productmanagement.exception.BadRequestException;
import com.productmanagement.exception.ResourceNotFoundException;
import com.productmanagement.repository.CartItemRepository;
import com.productmanagement.repository.CartRepository;
import com.productmanagement.repository.ProductsRepository;
import com.productmanagement.repository.UsersRepository;
import com.productmanagement.service.CartServiceInterface;
import com.productmanagement.util.ProductManagementMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CartService implements CartServiceInterface{

	private final ProductManagementMapper productManagementMapper;
	private final CartRepository cartRepository;
	private final CartItemRepository cartItemRepository;
	private final ProductsRepository productsRepository;
	private final UsersRepository usersRepository;

	@Override
	@Transactional
	public ResponseEntity<Void> addToCart(CartItemDto cartItemDto, String email) {
		Products product = productsRepository.findById(cartItemDto.getProductId())
				.orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + cartItemDto.getProductId()));
		if (!product.isEnabled()) {
			throw new BadRequestException("Product is not available");
		}
		Users user = findUser(email);
		Cart cart = cartRepository.findWithLockByUser(user).orElseGet(() -> {
			Cart newCart = new Cart();
			newCart.setUser(user);
			return cartRepository.save(newCart);
		});

		CartItem item = cart.getItems().stream()
				.filter(cartItem -> cartItem.getProduct().getProductId().equals(product.getProductId()))
				.findFirst()
				.orElseGet(() -> {
					CartItem newItem = new CartItem();
					newItem.setCart(cart);
					newItem.setProduct(product);
					cart.getItems().add(newItem);
					return newItem;
				});
		long quantity = (long) item.getQuantity() + cartItemDto.getQuantity();
		if (quantity > Integer.MAX_VALUE) {
			throw new BadRequestException("Quantity is too large");
		}
		item.setQuantity((int) quantity);
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "Product Added To Cart");
		return ResponseEntity.status(HttpStatus.OK).headers(headers).build();
	}

	@Override
	@Transactional
	public ResponseEntity<Void> updateCartItem(CartItemDto cartItemDto, String email) {
		Cart cart = findCartForChange(email);
		findItem(cart, cartItemDto.getProductId()).setQuantity(cartItemDto.getQuantity());
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "Cart Updated Successfully");
		return ResponseEntity.status(HttpStatus.OK).headers(headers).build();
	}

	@Override
	@Transactional
	public ResponseEntity<Void> removeCartItem(UUID productId, String email) {
		Cart cart = findCartForChange(email);
		CartItem item = findItem(cart, productId);
		cart.getItems().remove(item);
		cartItemRepository.delete(item);
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "Product Removed From Cart");
		return ResponseEntity.status(HttpStatus.NO_CONTENT).headers(headers).build();
	}

	@Override
	@Transactional(readOnly = true)
	public ResponseEntity<CartDto> findCart(String email) {
		Cart cart = cartRepository.findByUser(findUser(email)).orElseGet(Cart::new);
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "Cart Fetched Successfully");
		return ResponseEntity.status(HttpStatus.OK).headers(headers).body(productManagementMapper.convertCartToDto(cart));
	}

	private Cart findCartForChange(String email) {
		return cartRepository.findWithLockByUser(findUser(email))
				.orElseThrow(() -> new ResourceNotFoundException("Cart is empty"));
	}

	private CartItem findItem(Cart cart, UUID productId) {
		return cart.getItems().stream()
				.filter(item -> item.getProduct().getProductId().equals(productId))
				.findFirst()
				.orElseThrow(() -> new ResourceNotFoundException("Product is not in the cart"));
	}

	private Users findUser(String email) {
		return usersRepository.findByEmail(email)
				.orElseThrow(() -> new ResourceNotFoundException("User not found"));
	}

}
