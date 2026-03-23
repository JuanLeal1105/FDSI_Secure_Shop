package com.example.SecureShop.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.HashMap;
import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
public class ShoppingCart {
    private String shoppingCartId;
    private HashMap<String, Integer> productsList;

    public void addProduct(String productId, int quantity){
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }
        productsList.merge(productId, quantity, Integer::sum);
    }
}
