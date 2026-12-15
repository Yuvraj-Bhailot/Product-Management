package com.productmanagement.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.productmanagement.entity.Products;

public interface ProductsRepository extends JpaRepository<Products, UUID>{

	List<Products> findByCategoryCategoryId(Integer categoryId);
	boolean existsByCategoryCategoryId(Integer categoryId);
	
}
