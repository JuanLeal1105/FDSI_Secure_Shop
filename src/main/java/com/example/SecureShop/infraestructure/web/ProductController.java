package com.example.SecureShop.infraestructure.web;

import com.example.SecureShop.application.ProductService;
import com.example.SecureShop.infraestructure.web.dto.GeneralResponse;
import com.example.SecureShop.infraestructure.web.dto.model.ProductDTO;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/products")
@AllArgsConstructor
public class ProductController {
    private ProductService service;
    @GetMapping
    public ResponseEntity<GeneralResponse<List<ProductDTO>>> getAllProducts(){
        List<ProductDTO> list = service.getAllProducts();
        return ResponseEntity.ok(GeneralResponse.success(list, "Products Obtained Successfully"));
    }

}
