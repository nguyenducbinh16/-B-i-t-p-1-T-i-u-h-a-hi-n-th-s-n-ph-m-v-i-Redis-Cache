package com.example.productservice.mapper;

import com.example.productservice.dto.request.ProductRequestDTO;
import com.example.productservice.dto.response.ProductResponseDTO;
import com.example.productservice.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public ProductResponseDTO toResponseDTO(Product product) {
        if (product == null) {
            return null;
        }

        return ProductResponseDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .imageUrl(product.getImageUrl())
                .price(product.getPrice())
                .stock(product.getStock())
                .categoryId(product.getCategoryId())
                .createdAt(product.getCreatedAt())
                .updatedAt(product.getUpdatedAt())
                .build();
    }

    public Product toEntity(ProductRequestDTO requestDTO) {
        if (requestDTO == null) {
            return null;
        }

        return Product.builder()
                .name(requestDTO.getName())
                .description(requestDTO.getDescription())
                .imageUrl(requestDTO.getImageUrl())
                .price(requestDTO.getPrice())
                .stock(requestDTO.getStock())
                .categoryId(requestDTO.getCategoryId())
                .build();
    }

    public void updateEntity(Product product, ProductRequestDTO requestDTO) {
        if (requestDTO == null) {
            return;
        }

        if (requestDTO.getName() != null) {
            product.setName(requestDTO.getName());
        }
        if (requestDTO.getDescription() != null) {
            product.setDescription(requestDTO.getDescription());
        }
        if (requestDTO.getImageUrl() != null) {
            product.setImageUrl(requestDTO.getImageUrl());
        }
        if (requestDTO.getPrice() != null) {
            product.setPrice(requestDTO.getPrice());
        }
        if (requestDTO.getStock() != null) {
            product.setStock(requestDTO.getStock());
        }
        if (requestDTO.getCategoryId() != null) {
            product.setCategoryId(requestDTO.getCategoryId());
        }
    }
}