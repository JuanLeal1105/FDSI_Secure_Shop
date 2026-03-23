package com.example.SecureShop.infraestructure.persistence.repository;

import com.example.SecureShop.infraestructure.persistence.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, UUID> {
    ProductEntity findByName(String name);
}
