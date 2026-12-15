package com.productmanagement.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.productmanagement.dto.CategoryDto;
import com.productmanagement.service.CategoryServiceInterface;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@SecurityRequirement(name = "basicAuth")
public class CategoryController {

	private final CategoryServiceInterface categoryServiceInterface;

	@Operation(operationId = "saveCategory", summary = "Create Category", description = "This api is use to save category")
	@ApiResponses(value = { @ApiResponse(responseCode = "201", description = "Category Saved") })
	@PostMapping("/saveCategory")
	public ResponseEntity<Void> saveCategory(@Valid @RequestBody CategoryDto categoryDto) {
		return categoryServiceInterface.saveCategory(categoryDto);
	}

	@Operation(operationId = "updateCategory", summary = "Update Category", description = "This api is use to update existing category")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Category Updated"),
			@ApiResponse(responseCode = "404", description = "Category Not Found") })
	@PutMapping("/updateCategory")
	public ResponseEntity<Void> updateCategory(@RequestParam("categoryId") Integer categoryId,
			@Valid @RequestBody CategoryDto categoryDto) {
		return categoryServiceInterface.updateCategory(categoryId, categoryDto);
	}

	@Operation(operationId = "deleteCategory", summary = "Remove Category", description = "This api is use to remove category which has no products")
	@ApiResponses(value = { @ApiResponse(responseCode = "204", description = "Category Removed"),
			@ApiResponse(responseCode = "400", description = "Bad Request"),
			@ApiResponse(responseCode = "404", description = "Category Not Found") })
	@DeleteMapping("/deleteCategory")
	public ResponseEntity<Void> deleteCategory(@RequestParam("categoryId") Integer categoryId) {
		return categoryServiceInterface.deleteCategory(categoryId);
	}

	@Operation(operationId = "findAllCategory", summary = "Fetch Category", description = "This api is use to fetch all category")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Category Fetched") })
	@GetMapping("/findAllCategory")
	public ResponseEntity<List<CategoryDto>> findAllCategory() {
		return categoryServiceInterface.findAllCategory();
	}

}
