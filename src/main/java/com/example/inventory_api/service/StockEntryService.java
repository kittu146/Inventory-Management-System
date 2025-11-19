package com.example.inventory_api.service;


import com.example.inventory_api.model.StockEntry;
import java.util.List;

public interface StockEntryService {
    List<StockEntry> getAll();
    List<StockEntry> getByProductId(Long productId);
    StockEntry addStock(Long productId, int quantity);
    StockEntry removeStock(Long productId, int quantity);
}
