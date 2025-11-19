package com.example.inventory_api.controller;


import com.example.inventory_api.dto.ProductDto;
import com.example.inventory_api.model.Product;
import com.example.inventory_api.service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping
    public ResponseEntity<Product> create(@RequestBody ProductDto dto) {
        return ResponseEntity.ok(productService.create(dto));
    }

    @GetMapping("/search")
    public List<ProductDto> search(@RequestParam(required = false) String name,
                                   @RequestParam(required = false) Long categoryId) {
        List<Product> products = productService.search(name, categoryId);
        return products.stream().map(product -> {
            ProductDto dto = new ProductDto();
            dto.setId(product.getId());
            dto.setName(product.getName());
            dto.setDescription(product.getDescription());
            dto.setPrice(product.getPrice());
            dto.setActive(product.isActive());
            dto.setCategoryId(product.getCategory().getId());
            return dto;
        }).toList();
    }
    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable Long id, @RequestBody ProductDto dto) {
        return ResponseEntity.ok(productService.update(id, dto));
    }


    @PostMapping("/{id}/stock/in")
    public void stockIn(@PathVariable Long id, @RequestParam int quantity) {
        productService.addStock(id, quantity);
    }

    @PostMapping("/{id}/stock/out")
    public void stockOut(@PathVariable Long id, @RequestParam int quantity) {
        productService.removeStock(id, quantity);
    }
}
