package com.dhanu.product_service.service;

import com.dhanu.product_service.dto.ProductRequestDto;
import com.dhanu.product_service.dto.ProductResponseDto;
import com.dhanu.product_service.entity.Product;
import com.dhanu.product_service.exception.ResourceNotfoundException;
import com.dhanu.product_service.mapper.ProductMapper;
import com.dhanu.product_service.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl
        implements ProductService {

    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository){
        this.repository = repository;
    }
    @Override
    public ProductResponseDto createProduct(ProductRequestDto dto) {
        Product product =
                Product.builder()
                        .name(dto.getName())
                        .description((dto.getDescription()))
                        .price(dto.getPrice())
                        .stockQuantity(dto.getStockQuantity())
                        .build();

        Product saved = repository.save(product);
        return ProductMapper
                .toResponseDto(saved);
    }

    @Override
    public List<ProductResponseDto> getAllProducts() {
        List<Product> products = repository.findAll();

        return products.stream()
                .map(ProductMapper::toResponseDto)
                .toList();
    }

    @Override
    public ProductResponseDto getProductById(Long id) {

        Product product =
                repository.findById(id)
                        .orElseThrow(
                                ()-> new ResourceNotfoundException(
                                        "Product not found"));
        return ProductMapper
                .toResponseDto(product);
    }

    @Override
    public ProductResponseDto updateProduct(Long id, ProductRequestDto dto) {

        Product product =
                repository.findById(id)
                        .orElseThrow(
                                ()-> new ResourceNotfoundException(
                                        "Product id not found"));

        product.setName(dto.getName());
        product.setDescription((dto.getDescription()));
        product.setPrice(dto.getPrice());
        product.setStockQuantity(dto.getStockQuantity());

        Product updated = repository.save(product);

        return ProductMapper
                .toResponseDto(updated);
    }

    @Override
    public void deleteProduct(Long id) {

        Product product =
                repository.findById(id)
                        .orElseThrow(
                                ()-> new ResourceNotfoundException(
                                        "Product not found to delete"));

        repository.delete(product);
    }

    @Override
    public Product getProductEntityById(Long id) {
        return repository.findById(id)
                .orElseThrow(()->
                        new ResourceNotfoundException(
                                "product not found"));
    }

    @Override
    public Product saveProduct(Product product) {
        return repository.save(product);
    }


    @Override
    public void reduceStock(
            Long id,
            Integer quantity) {

        Product product =
                repository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotfoundException(
                                        "Product not found"));

        if (product.getStockQuantity() < quantity) {
            throw new IllegalArgumentException(
                    "Insufficient stock");
        }

        product.setStockQuantity(
                product.getStockQuantity() - quantity);

        repository.save(product);
    }


}
