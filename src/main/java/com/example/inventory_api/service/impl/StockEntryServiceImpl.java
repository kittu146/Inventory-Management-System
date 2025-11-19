package com.example.inventory_api.service.impl;


import com.example.inventory_api.StockType;
import com.example.inventory_api.model.Product;
import com.example.inventory_api.model.StockEntry;
import com.example.inventory_api.repository.ProductRepository;
import com.example.inventory_api.repository.StockEntryRepository;
import com.example.inventory_api.service.StockEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class StockEntryServiceImpl implements StockEntryService {

    @Autowired
    private StockEntryRepository stockEntryRepository;

    @Autowired
    private ProductRepository productRepository;

    @Override
    public List<StockEntry> getAll() {
        return stockEntryRepository.findAll();
    }

    @Override
    public List<StockEntry> getByProductId(Long productId) {
        return stockEntryRepository.findByProductId(productId);
    }

    @Override
    public StockEntry addStock(Long productId, int quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found with id " + productId));

        StockEntry entry = new StockEntry();
        entry.setProduct(product);
        entry.setQuantity(quantity);
        entry.setType(StockType.IN);
        entry.setTimestamp(LocalDateTime.now());
        return stockEntryRepository.save(entry);
    }

    @Override
    public StockEntry removeStock(Long productId, int quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found with id " + productId));

        StockEntry entry = new StockEntry();
        entry.setProduct(product);
        entry.setQuantity(quantity);
        entry.setType(StockType.OUT);
        entry.setTimestamp(LocalDateTime.now());
        return stockEntryRepository.save(entry);
    }
}
