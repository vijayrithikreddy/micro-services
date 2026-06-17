package com.ecommerce.productservice.dto;

import com.ecommerce.productservice.enums.ProductCategory;
import com.ecommerce.productservice.enums.ProductStatus;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ProductRequestDto {

    @NotBlank
    private String name;

    @NotBlank
    private String description;

    @Min(1)
    private int price;

    @NotNull
    private ProductCategory category;

    @NotNull
    private ProductStatus status;

    @NotNull
    @Min(0)
    private Integer stockQuantity;

    @NotBlank
    private String brand;

    @NotNull
    private Double rating;
}