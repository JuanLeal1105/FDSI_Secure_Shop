package com.example.SecureShop.infraestructure.persistence.repository.mapper;

import com.example.SecureShop.infraestructure.persistence.entity.CartItemEntity;
import com.example.SecureShop.infraestructure.persistence.entity.ProductEntity;
import com.example.SecureShop.infraestructure.persistence.entity.ShoppingCartEntity;
import com.example.SecureShop.infraestructure.persistence.repository.ProductRepository;
import com.example.SecureShop.model.ShoppingCart;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
@AllArgsConstructor
public class ShoppingCartMapper {
    private final ProductRepository productRepository;

    public ShoppingCartEntity toEntity(ShoppingCart cart) {
        ShoppingCartEntity entity = new ShoppingCartEntity();
        if (cart.getShoppingCartId() != null) {
            entity.setShoppingCartId(UUID.fromString(cart.getShoppingCartId()));
        }

        List<CartItemEntity> items = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : cart.getProductsList().entrySet()) {
            UUID productId = UUID.fromString(entry.getKey());
            int quantity = entry.getValue();

            ProductEntity product = productRepository.findById(productId).orElseThrow(() -> new RuntimeException("Product not found"));
            CartItemEntity item = new CartItemEntity();
            item.setCart(entity);
            item.setProduct(product);
            item.setQuantity(quantity);

            items.add(item);
        }
        entity.setItems(items);

        return entity;
    }

    public ShoppingCart toDomain(ShoppingCartEntity cart){
        HashMap<String, Integer> productsMap = new HashMap<>();

        for (CartItemEntity item : cart.getItems()) {
            String productId = item.getProduct().getProductId().toString();
            productsMap.put(productId, item.getQuantity());
        }

        return new ShoppingCart(
                cart.getShoppingCartId().toString(),
                productsMap
        );
    }
}
