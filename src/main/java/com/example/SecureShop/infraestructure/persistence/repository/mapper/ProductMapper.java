package com.example.SecureShop.infraestructure.persistence.repository.mapper;

import com.example.SecureShop.infraestructure.persistence.entity.ProductEntity;
import com.example.SecureShop.infraestructure.web.dto.model.ProductDTO;
import com.example.SecureShop.model.Product;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ProductMapper {
    public Product toDomain(ProductEntity entity) {
        if (entity == null) return null;

        return new Product(
                entity.getProductId().toString(),
                entity.getName(),
                entity.getDescription(),
                entity.getStock(),
                entity.getValue()
        );
    }

    public ProductEntity toEntity(Product product) {
        if (product == null) return null;

        ProductEntity entity = new ProductEntity();
        if (product.getProductId() != null) {
            entity.setProductId(UUID.fromString(product.getProductId()));
        }
        entity.setName(product.getName());
        entity.setDescription(product.getDescription());
        entity.setStock(product.getStock());
        entity.setValue(product.getValue());

        return entity;
    }

    public ProductDTO toDTO(ProductEntity entity){
        return new ProductDTO(entity.getName(), entity.getDescription());
    }
}
