package com.productmanagement.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.productmanagement.dto.CategoryDto;

public interface CategoryServiceInterface {

	public ResponseEntity<Void> saveCategory(CategoryDto categoryDto);
	public ResponseEntity<Void> updateCategory(Integer categoryId, CategoryDto categoryDto);
	public ResponseEntity<Void> deleteCategory(Integer categoryId);
	public ResponseEntity<List<CategoryDto>> findAllCategory();
	
}
