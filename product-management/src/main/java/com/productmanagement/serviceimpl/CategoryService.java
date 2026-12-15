package com.productmanagement.serviceimpl;

import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.productmanagement.dto.CategoryDto;
import com.productmanagement.entity.Category;
import com.productmanagement.exception.BadRequestException;
import com.productmanagement.exception.ResourceNotFoundException;
import com.productmanagement.repository.CategoryRepository;
import com.productmanagement.repository.ProductsRepository;
import com.productmanagement.service.CategoryServiceInterface;
import com.productmanagement.util.ProductManagementMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryService implements CategoryServiceInterface{

	private final ProductManagementMapper productManagementMapper;
	private final CategoryRepository categoryRepository;
	private final ProductsRepository productsRepository;

	@Override
	public ResponseEntity<Void> saveCategory(CategoryDto categoryDto) {
		Category category = new Category();
		category.setCategoryName(categoryDto.getCategoryName());
		categoryRepository.save(category);
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "Category Saved Successfully");
		return ResponseEntity.status(HttpStatus.CREATED).headers(headers).build();
	}

	@Override
	@Transactional
	public ResponseEntity<Void> updateCategory(Integer categoryId, CategoryDto categoryDto) {
		Category category = findCategory(categoryId);
		category.setCategoryName(categoryDto.getCategoryName());
		categoryRepository.save(category);
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "Category Updated Successfully");
		return ResponseEntity.status(HttpStatus.OK).headers(headers).build();
	}

	@Override
	@Transactional
	public ResponseEntity<Void> deleteCategory(Integer categoryId) {
		Category category = findCategory(categoryId);
		if (productsRepository.existsByCategoryCategoryId(categoryId)) {
			throw new BadRequestException("Category has products and cannot be deleted");
		}
		categoryRepository.delete(category);
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "Category Deleted Successfully");
		return ResponseEntity.status(HttpStatus.NO_CONTENT).headers(headers).build();
	}

	@Override
	public ResponseEntity<List<CategoryDto>> findAllCategory() {
		List<CategoryDto> categoryList = categoryRepository.findAll().stream()
				.map(productManagementMapper::convertCategoryToDto).toList();
		HttpHeaders headers = new HttpHeaders();
		headers.add("message", "All Category Fetched Successfully");
		return ResponseEntity.status(HttpStatus.OK).headers(headers).body(categoryList);
	}

	private Category findCategory(Integer categoryId) {
		return categoryRepository.findById(categoryId)
				.orElseThrow(() -> new ResourceNotFoundException("Category not found with id " + categoryId));
	}

}
