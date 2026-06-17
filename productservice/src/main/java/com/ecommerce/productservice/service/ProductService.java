package com.ecommerce.productservice.service;

import com.ecommerce.productservice.dto.ProductRequestDto;
import com.ecommerce.productservice.dto.ProductResponseDto;

import java.util.List;

public interface ProductService {

    ProductResponseDto createProduct(ProductRequestDto requestDto);

    ProductResponseDto getProductById(String id);

    List<ProductResponseDto> getAllProducts();

    ProductResponseDto updateProduct(String id, ProductRequestDto requestDto);

    void deleteProduct(String id);
}