package com.example.inventory_api.service.impl;


import com.example.inventory_api.StockType;
import com.example.inventory_api.dto.ProductDto;
import com.example.inventory_api.model.Category;
import com.example.inventory_api.model.Product;
import com.example.inventory_api.model.StockEntry;
import com.example.inventory_api.repository.CategoryRepository;
import com.example.inventory_api.repository.ProductRepository;
import com.example.inventory_api.repository.StockEntryRepository;
import com.example.inventory_api.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private StockEntryRepository stockEntryRepository;

    @Override
    public Product create(ProductDto dto) {
        if (dto.getCategoryId() == null) {
            throw new IllegalArgumentException("Category ID must not be null");
        }

        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new IllegalArgumentException("Category not found with id " + dto.getCategoryId()));

        Product product = new Product();
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setActive(dto.isActive());
        product.setCategory(category);

        return productRepository.save(product);
    }

    @Override
    public Product update(Long id, ProductDto dto) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product not found with id " + id));

        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());

        if (dto.getCategoryId() != null) {
            Category category = categoryRepository.findById(dto.getCategoryId())
                    .orElseThrow(() -> new IllegalArgumentException("Category not found with id " + dto.getCategoryId()));
            product.setCategory(category);
        }

        return productRepository.save(product);
    }

    @Override
    public List<Product> search(String name, Long categoryId) {
        if (name != null && categoryId != null) {
            return productRepository.findByNameContainingAndCategoryId(name, categoryId);
        } else if (name != null) {
            return productRepository.findByNameContaining(name);
        } else if (categoryId != null) {
            return productRepository.findByCategoryId(categoryId);
        } else {
            return productRepository.findAll();
        }
    }

    @Override
    public void addStock(Long productId, int quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found with id " + productId));

        StockEntry entry = new StockEntry();
        entry.setProduct(product);
        entry.setQuantity(quantity);
        entry.setType(StockType.IN);
        entry.setTimestamp(LocalDateTime.now());
        stockEntryRepository.save(entry);
    }

    @Override
    public void removeStock(Long productId, int quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found with id " + productId));

        StockEntry entry = new StockEntry();
        entry.setProduct(product);
        entry.setQuantity(quantity);
        entry.setType(StockType.OUT);
        entry.setTimestamp(LocalDateTime.now());
        stockEntryRepository.save(entry);
    }
}
