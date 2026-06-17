package com.ecommerce.productservice.dto;

import com.ecommerce.productservice.enums.ProductCategory;
import com.ecommerce.productservice.enums.ProductStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductResponseDto {

    private String id;

    private String name;

    private String description;

    private int price;

    private ProductCategory category;

    private ProductStatus status;

    private Integer stockQuantity;

    private String brand;

    private Double rating;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}