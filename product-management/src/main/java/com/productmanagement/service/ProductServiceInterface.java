package com.productmanagement.service;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;

import com.productmanagement.dto.ProductsDto;

public interface ProductServiceInterface {

	public ResponseEntity<Void> saveProduct(ProductsDto productDto);
	public ResponseEntity<Void> updateProduct(UUID productId, ProductsDto productDto);
	public ResponseEntity<Void> updateInventory(UUID productId, int quantity);
	public ResponseEntity<Void> updateProductStatus(UUID productId, boolean enabled);
	public ResponseEntity<List<ProductsDto>> findAllProduct();
	public ResponseEntity<List<ProductsDto>> findProductByCategory(Integer categoryId);
	
}
