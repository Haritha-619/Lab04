package com.example.lab4.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

public class ProductDTO {
    private long id;

    @NotBlank(message = "Name cannot be left blank")
    private String name;

    @NotBlank(message = "Category cannot be left blank")
    private String category;

    @Min(value = 0,message = "Price cannot be a negative value")
    private double price;

    @Min(value = 0,message = "Quantity cannot be a negative value")
    private double qty;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getQty() {
        return qty;
    }

    public void setQty(double qty) {
        this.qty = qty;
    }

}