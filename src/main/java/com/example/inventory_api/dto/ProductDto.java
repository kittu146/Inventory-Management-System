package com.example.inventory_api.dto;

public class ProductDto {
    private String name;
    private String description;
    private double price;
    private Long categoryId;
    private boolean active;
    public ProductDto(){

    }
    public ProductDto(String name,String description,double price,Long categoryId){
        this.name=name;
        this.description=description;
        this.price=price;
        this.categoryId=categoryId;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }

    public void setId(Long id) {
    }




    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean isActive() {
        return false;
    }
}
