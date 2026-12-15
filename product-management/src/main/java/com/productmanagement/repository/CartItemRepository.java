package com.productmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.productmanagement.entity.CartItem;

public interface CartItemRepository extends JpaRepository<CartItem, Integer>{

}
