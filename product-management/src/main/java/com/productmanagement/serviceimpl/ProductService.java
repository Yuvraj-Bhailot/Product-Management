package com.productmanagement.serviceimpl;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.productmanagement.dto.ProductsDto;
import com.productmanagement.entity.Category;
import com.productmanagement.entity.Inventory;
import com.productmanagement.entity.Products;
import com.productmanagement.exception.BadRequestException;
import com.productmanagement.exception.ResourceNotFoundException;
import com.productmanagement.repository.CategoryRepository;
import com.productmanagement.repository.InventoryRepository;
import com.productmanagement.repository.ProductsRepository;
import com.productmanagement.service.ProductServiceInterface;
import com.productmanagement.util.ProductManagementMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService implements ProductServiceInterface{

	private final ProductManagementMapper productManagementMapper;
	private final ProductsRepository productsRepository;
	private final CategoryRepository categoryRepository;
	private final InventoryRepository inventoryRepository;

	@Override
	@Transactional
	public ResponseEntity<Void> saveProduct(ProductsDto productDto) {
		if (productDto.getQuantity() == null) {
			throw new BadRequestException("quantity is required");
		}
		validatePrice(productDto.getPrice());
		Products product = new Products();
		product.setProductName(productDto.getProductName());
		product.setDescription(productDto.getDescription());
		product.setPrice(productDto.getPrice());
		product.setCategory(findCategory(productDto.getCategoryId()));
		productsRepository.save(product);

		Inventory inventory = new Inventory();
		inventory.setProduct(product);
		inventory.setQuantity(productDto.getQuantity());
		inventoryRepository.save(inventory);
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "Product Saved Successfully");
		return ResponseEntity.status(HttpStatus.CREATED).headers(headers).build();
	}

	@Override
	@Transactional
	public ResponseEntity<Void> updateProduct(UUID productId, ProductsDto productDto) {
		validatePrice(productDto.getPrice());
		Products product = findProduct(productId);
		product.setProductName(productDto.getProductName());
		product.setDescription(productDto.getDescription());
		product.setPrice(productDto.getPrice());
		product.setCategory(findCategory(productDto.getCategoryId()));
		productsRepository.save(product);
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "Product Updated Successfully");
		return ResponseEntity.status(HttpStatus.OK).headers(headers).build();
	}

	@Override
	@Transactional
	public ResponseEntity<Void> updateInventory(UUID productId, int quantity) {
		if (quantity < 0) {
			throw new BadRequestException("Quantity cannot be negative");
		}
		Inventory inventory = inventoryRepository.findWithLockByProductProductId(productId)
				.orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + productId));
		inventory.setQuantity(quantity);
		inventoryRepository.save(inventory);
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "Inventory Updated Successfully");
		return ResponseEntity.status(HttpStatus.OK).headers(headers).build();
	}

	@Override
	@Transactional
	public ResponseEntity<Void> updateProductStatus(UUID productId, boolean enabled) {
		Products product = findProduct(productId);
		product.setEnabled(enabled);
		productsRepository.save(product);
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "Product Status Updated Successfully");
		return ResponseEntity.status(HttpStatus.OK).headers(headers).build();
	}

	@Override
	public ResponseEntity<List<ProductsDto>> findAllProduct() {
		List<ProductsDto> productList = productsRepository.findAll().stream().map(this::convertToDto).toList();
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "All Product Fetched Successfully");
		return ResponseEntity.status(HttpStatus.OK).headers(headers).body(productList);
	}

	@Override
	public ResponseEntity<List<ProductsDto>> findProductByCategory(Integer categoryId) {
		findCategory(categoryId);
		List<ProductsDto> productList = productsRepository.findByCategoryCategoryId(categoryId).stream()
				.filter(Products::isEnabled).map(this::convertToDto).toList();
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "Product Fetched Successfully");
		return ResponseEntity.status(HttpStatus.OK).headers(headers).body(productList);
	}

	private ProductsDto convertToDto(Products product) {
		ProductsDto productDto = productManagementMapper.convertProductToDto(product);
		productDto.setQuantity(inventoryRepository.findByProductProductId(product.getProductId())
				.map(Inventory::getQuantity).orElse(0));
		productDto.setEnabled(product.isEnabled());
		return productDto;
	}

	private void validatePrice(Double price) {
		if (price <= 0) {
			throw new BadRequestException("Price must be greater than 0");
		}
	}

	private Products findProduct(UUID productId) {
		return productsRepository.findById(productId)
				.orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + productId));
	}

	private Category findCategory(Integer categoryId) {
		return categoryRepository.findById(categoryId)
				.orElseThrow(() -> new ResourceNotFoundException("Category not found with id " + categoryId));
	}

}
