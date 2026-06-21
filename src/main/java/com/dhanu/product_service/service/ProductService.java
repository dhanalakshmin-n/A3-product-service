package com.dhanu.product_service.service;

import com.dhanu.product_service.dto.ProductRequestDto;
import com.dhanu.product_service.dto.ProductResponseDto;
import com.dhanu.product_service.entity.Product;

import java.util.List;

public interface ProductService {
    ProductResponseDto createProduct(
            ProductRequestDto dto
    );

    List<ProductResponseDto> getAllProducts();

    ProductResponseDto getProductById(Long id);

    ProductResponseDto updateProduct(Long id, ProductRequestDto dto);

    void deleteProduct(Long id);

    Product getProductEntityById(Long id);

    Product saveProduct(Product product);

    void reduceStock(Long is, Integer quantity);

}
