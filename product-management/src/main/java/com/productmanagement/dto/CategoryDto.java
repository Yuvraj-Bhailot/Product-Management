package com.productmanagement.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CategoryDto {

	private Integer categoryId;
	@NotBlank
	private String categoryName;

}