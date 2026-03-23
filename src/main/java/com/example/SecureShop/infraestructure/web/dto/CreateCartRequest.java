package com.example.SecureShop.infraestructure.web.dto;

import lombok.Data;

@Data
public class CreateCartRequest {
    private String name;
    private int quantity;
}
