package com.productmanagement.entity;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "products")
public class Products {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID productId;
	@Column(nullable = false, unique = true)
	private String productName;
	private String description;
	@Column(nullable = false)
	private Double price;
	private boolean enabled = true;
	
	@ManyToOne(optional = false)
	@JoinColumn(name = "category_id")
	private Category category;

}