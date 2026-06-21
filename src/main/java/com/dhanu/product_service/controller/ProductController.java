package com.dhanu.product_service.controller;

import com.dhanu.product_service.dto.GenericResponse;
import com.dhanu.product_service.dto.ProductRequestDto;
import com.dhanu.product_service.dto.ProductResponseDto;
import com.dhanu.product_service.dto.StockUpdateRequest;
import com.dhanu.product_service.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(
            ProductService service
    ){
        this.service = service;
    }

    @PostMapping
    public GenericResponse<ProductResponseDto> createProduct(
            @Valid @RequestBody ProductRequestDto dto
    ){
        ProductResponseDto response =
                service.createProduct(dto);
        return GenericResponse
                .<ProductResponseDto> builder()
                .success(true)
                .message("Product created")
                .data(response)
                .build();}

    @GetMapping
    public GenericResponse<List<ProductResponseDto>> getAllProducts(){

        List<ProductResponseDto> response =
                service.getAllProducts();
        return GenericResponse
                .<List<ProductResponseDto>>builder()
                .success(true)
                .message("products fetched")
                .data(response)
                .build();
    }

    @GetMapping("/{id}")
    public ProductResponseDto getProductById(
            @PathVariable Long id){

        return service.getProductById(id);
    }

    @PutMapping("/{id}")
    public GenericResponse<ProductResponseDto> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequestDto dto) {

        ProductResponseDto response =
                service.updateProduct(id, dto);

        return GenericResponse
                .<ProductResponseDto>builder()
                .success(true)
                .message("Product updated")
                .data(response)
                .build();

    }

    @DeleteMapping("/{id}")
    public GenericResponse<Object> deleteProduct(
            @PathVariable Long id){

        service.deleteProduct(id);

        return GenericResponse
                .<Object>builder()
                .success(true)
                .message("deleted")
                .data(null)
                .build();

    }

    @PutMapping("/{id}/stock")
    public ResponseEntity<Void> reduceStock(
            @PathVariable Long id,
            @RequestBody StockUpdateRequest request
    ) {
        service.reduceStock(
                id,
                request.quantity());

        return ResponseEntity.ok().build();
    }
}
