package com.example.inventory_api.service;

import com.example.inventory_api.dto.ProductDto;
import com.example.inventory_api.model.Product;

import java.util.List;

public interface ProductService {
    Product create(ProductDto dto);
    Product update(Long id, ProductDto dto);
    List<Product> search(String name, Long categoryId);
    void addStock(Long productId, int quantity);
    void removeStock(Long productId, int quantity);
}
