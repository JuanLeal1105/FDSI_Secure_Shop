package com.example.SecureShop.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Product {
    private String productId;
    private String name;
    private String description;
    private int stock;
    private int value;
}
