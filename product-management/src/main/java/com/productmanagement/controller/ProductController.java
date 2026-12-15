package com.productmanagement.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.productmanagement.dto.ProductsDto;
import com.productmanagement.service.ProductServiceInterface;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@SecurityRequirement(name = "basicAuth")
public class ProductController {

	private final ProductServiceInterface productServiceInterface;

	@Operation(operationId = "saveProduct", summary = "Create Product", description = "This api is use to save product, quantity is the starting stock")
	@ApiResponses(value = { @ApiResponse(responseCode = "201", description = "Product Saved"),
			@ApiResponse(responseCode = "400", description = "Bad Request"),
			@ApiResponse(responseCode = "404", description = "Category Not Found") })
	@PostMapping("/saveProduct")
	public ResponseEntity<Void> saveProduct(@Valid @RequestBody ProductsDto productDto) {
		return productServiceInterface.saveProduct(productDto);
	}

	@Operation(operationId = "updateProduct", summary = "Update Product", description = "This api is use to update name, description, price and category of product, quantity and enabled in body are ignored")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Product Updated"),
			@ApiResponse(responseCode = "400", description = "Bad Request"),
			@ApiResponse(responseCode = "404", description = "Product Or Category Not Found") })
	@PutMapping("/updateProduct")
	public ResponseEntity<Void> updateProduct(@RequestParam("productId") UUID productId,
			@Valid @RequestBody ProductsDto productDto) {
		return productServiceInterface.updateProduct(productId, productDto);
	}

	@Operation(operationId = "updateInventory", summary = "Update Inventory", description = "This api is use to set stock quantity of product")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Inventory Updated"),
			@ApiResponse(responseCode = "400", description = "Bad Request"),
			@ApiResponse(responseCode = "404", description = "Product Not Found") })
	@PutMapping("/updateInventory")
	public ResponseEntity<Void> updateInventory(@RequestParam("productId") UUID productId,
			@RequestParam("quantity") int quantity) {
		return productServiceInterface.updateInventory(productId, quantity);
	}

	@Operation(operationId = "updateProductStatus", summary = "Enable or disable product", description = "This api is use to enable or disable product")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Product Status Updated"),
			@ApiResponse(responseCode = "404", description = "Product Not Found") })
	@PutMapping("/updateProductStatus")
	public ResponseEntity<Void> updateProductStatus(@RequestParam("productId") UUID productId,
			@RequestParam("enabled") boolean enabled) {
		return productServiceInterface.updateProductStatus(productId, enabled);
	}

	@Operation(operationId = "findAllProduct", summary = "Fetch Product", description = "This api is use to fetch all product including disabled")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Product Fetched") })
	@GetMapping("/findAllProduct")
	public ResponseEntity<List<ProductsDto>> findAllProduct() {
		return productServiceInterface.findAllProduct();
	}

	@Operation(operationId = "findProductByCategory", summary = "Fetch Product", description = "This api is use to fetch enabled product by category")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Product Fetched"),
			@ApiResponse(responseCode = "404", description = "Category Not Found") })
	@GetMapping("/findProductByCategory")
	public ResponseEntity<List<ProductsDto>> findProductByCategory(@RequestParam("categoryId") Integer categoryId) {
		return productServiceInterface.findProductByCategory(categoryId);
	}

}
