package com.dhanu.product_service.mapper;

import com.dhanu.product_service.dto.ProductResponseDto;
import com.dhanu.product_service.entity.Product;

public class ProductMapper {

    public static ProductResponseDto
    toResponseDto(
            Product product){
        return ProductResponseDto
                .builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .stockQuantity(product.getStockQuantity())
                .build();
    }
}
