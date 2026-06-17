package com.ecommerce.productservice.model;


import com.ecommerce.productservice.enums.ProductCategory;
import com.ecommerce.productservice.enums.ProductStatus;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document(collection = "products")
public class Product {

    @Id
    private String id;
    @NotBlank
    private String name;
    @NotBlank
    private String description;
    @NotNull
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

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;


}

