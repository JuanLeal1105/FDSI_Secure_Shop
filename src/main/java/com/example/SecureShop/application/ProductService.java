package com.example.SecureShop.application;

import com.example.SecureShop.infraestructure.persistence.entity.ProductEntity;
import com.example.SecureShop.infraestructure.persistence.repository.ProductRepository;
import com.example.SecureShop.infraestructure.persistence.repository.mapper.ProductMapper;
import com.example.SecureShop.infraestructure.web.dto.model.ProductDTO;
import com.example.SecureShop.model.Product;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class ProductService {

    private final ProductRepository repository;
    private final ProductMapper mapper;

    public void decreaseStock(String productId, int quantity) {
        ProductEntity entity = repository.findById(UUID.fromString(productId)).orElseThrow(() -> new RuntimeException("Product not found"));
        Product product = mapper.toDomain(entity);

        if (product.getStock() < quantity) {
            throw new RuntimeException("Not enough stock");
        }
        product.setStock(product.getStock() - quantity);
        ProductEntity updatedEntity = mapper.toEntity(product);
        repository.save(updatedEntity);
    }

    public void increaseStock(String productId, int quantity) {
        ProductEntity entity = repository.findById(UUID.fromString(productId)).orElseThrow(() -> new RuntimeException("Product not found"));
        Product product = mapper.toDomain(entity);
        product.setStock(product.getStock() + quantity);
        ProductEntity updatedEntity = mapper.toEntity(product);
        repository.save(updatedEntity);
    }

    public List<ProductDTO> getAllProducts() {
        List<ProductEntity> list = repository.findAll();
        return list.stream().map(mapper::toDTO).toList();
    }
}
