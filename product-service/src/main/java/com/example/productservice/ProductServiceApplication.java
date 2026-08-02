package com.example.productservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching  // ✅ Kích hoạt Cache
public class ProductServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(ProductServiceApplication.class, args);
        System.out.println("🚀 Product Service started on port 8082");
        System.out.println("📚 Redis Cache enabled with TTL: 30 minutes");
        System.out.println("🔍 Check: http://localhost:8082/api/products");
    }
}