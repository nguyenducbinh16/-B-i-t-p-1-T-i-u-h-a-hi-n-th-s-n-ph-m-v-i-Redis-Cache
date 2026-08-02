package com.example.productservice.service.impl;

import com.example.productservice.dto.request.ProductRequestDTO;
import com.example.productservice.dto.response.ProductResponseDTO;
import com.example.productservice.entity.Product;
import com.example.productservice.exception.ResourceNotFoundException;
import com.example.productservice.mapper.ProductMapper;
import com.example.productservice.repository.ProductRepository;
import com.example.productservice.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    // ✅ Cache-aside pattern: Kiểm tra cache trước, nếu không có thì đọc DB
    @Override
    @Cacheable(value = "products", key = "#id")
    public ProductResponseDTO getProductById(Long id) {
        log.info("🔄 [CACHE MISS] Fetching product from DATABASE for id: {}", id);

        // Giả lập độ trễ database ~200ms
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", id));

        log.info("✅ [CACHE MISS] Product found: {}", product.getName());
        return productMapper.toResponseDTO(product);
    }

    @Override
    public List<ProductResponseDTO> getAllProducts() {
        log.info("📋 Fetching all products from DATABASE");

        return productRepository.findAll()
                .stream()
                .map(productMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ProductResponseDTO createProduct(ProductRequestDTO requestDTO) {
        log.info("🆕 Creating new product: {}", requestDTO.getName());

        Product product = productMapper.toEntity(requestDTO);
        Product savedProduct = productRepository.save(product);

        log.info("✅ Product created successfully with id: {}", savedProduct.getId());
        return productMapper.toResponseDTO(savedProduct);
    }

    // ✅ Tự động xóa cache khi update (@CacheEvict)
    @Override
    @CacheEvict(value = "products", key = "#id")
    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO requestDTO) {
        log.info("🗑️ [CACHE EVICT] Evicting cache for product id: {}", id);

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", id));

        productMapper.updateEntity(product, requestDTO);
        Product updatedProduct = productRepository.save(product);

        log.info("✅ Product updated successfully: {}", id);
        return productMapper.toResponseDTO(updatedProduct);
    }

    // ✅ Tự động xóa cache khi delete (@CacheEvict)
    @Override
    @CacheEvict(value = "products", key = "#id")
    public void deleteProduct(Long id) {
        log.info("🗑️ [CACHE EVICT] Evicting cache for deleted product id: {}", id);

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", id));

        productRepository.delete(product);
        log.info("✅ Product deleted successfully: {}", id);
    }

    // ✅ Xóa toàn bộ cache
    @Override
    @CacheEvict(value = "products", allEntries = true)
    public void clearCache() {
        log.info("🗑️ [CACHE EVICT] Clearing ALL product cache");
    }
}