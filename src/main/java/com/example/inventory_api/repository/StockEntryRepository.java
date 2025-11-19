package com.example.inventory_api.repository;


import com.example.inventory_api.model.StockEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StockEntryRepository extends JpaRepository<StockEntry, Long> {
    List<StockEntry> findByProductId(Long productId);
}
