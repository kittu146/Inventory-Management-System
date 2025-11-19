package com.example.inventory_api.model;


import com.example.inventory_api.StockType;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class StockEntry {
    @Id @GeneratedValue
    private Long id;

    @ManyToOne
    @JsonBackReference
    private Product product;

    private int quantity;
    private LocalDateTime timestamp;

    @Enumerated(EnumType.STRING)
    private StockType type;
    public StockEntry() {}

    // Parameterized constructor for convenience
    public StockEntry(Product product, int quantity, StockType type) {
        this.product = product;
        this.quantity = quantity;
        this.type = type;
        this.timestamp = LocalDateTime.now(); // automatically set timestamp
    }
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public StockType getType() { return type; }
    public void setType(StockType type) { this.type = type; }
}
