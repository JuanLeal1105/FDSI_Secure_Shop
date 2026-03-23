package com.example.SecureShop.infraestructure.persistence.entity;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Data
@Table(name = "cartItems")
public class CartItemEntity {

    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    private ShoppingCartEntity cart;

    @ManyToOne
    private ProductEntity product;

    private int quantity;
}
