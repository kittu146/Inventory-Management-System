package com.example.inventory_api.controller;
import com.example.inventory_api.model.StockEntry;
import com.example.inventory_api.service.StockEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/stock")
public class StockEntryController {

    @Autowired
    private StockEntryService stockEntryService;

    @GetMapping
    public List<StockEntry> getAll() {
        return stockEntryService.getAll();
    }

    @GetMapping("/product/{productId}")
    public List<StockEntry> getByProduct(@PathVariable Long productId) {
        return stockEntryService.getByProductId(productId);
    }

    @PostMapping("/in")
    public StockEntry stockIn(@RequestBody Map<String, Object> body) {
        Long productId = Long.valueOf(body.get("productId").toString());
        int quantity = Integer.parseInt(body.get("quantity").toString());
        return stockEntryService.addStock(productId, quantity);
    }

    @PostMapping("/out")
    public StockEntry stockOut(@RequestBody Map<String, Object> body) {
        Long productId = Long.valueOf(body.get("productId").toString());
        int quantity = Integer.parseInt(body.get("quantity").toString());
        return stockEntryService.removeStock(productId, quantity);
    }
}
