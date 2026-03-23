package com.example.SecureShop.infraestructure.web;

import com.example.SecureShop.application.ShoppingCartService;
import com.example.SecureShop.infraestructure.persistence.repository.mapper.ShoppingCartMapper;
import com.example.SecureShop.infraestructure.web.dto.CreateCartRequest;
import com.example.SecureShop.infraestructure.web.dto.GeneralResponse;
import com.example.SecureShop.model.ShoppingCart;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/shoppingCart")
@AllArgsConstructor
public class ShoppingCartController {
    private ShoppingCartService service;

    @GetMapping
    public ResponseEntity<GeneralResponse<List<ShoppingCart>>> getAllCarts(){
        List<ShoppingCart> list = service.getAll();
        return ResponseEntity.ok(GeneralResponse.success(list, "Shopping Carts Obtained Successfully"));
    }

    @PostMapping
    public ResponseEntity<GeneralResponse<ShoppingCart>> createShoppingCart (@RequestBody CreateCartRequest request){
        ShoppingCart newCart = service.createCart(request.getName(), request.getQuantity());
        return ResponseEntity.ok(GeneralResponse.success(newCart, "Cart Created Successfully"));
    }

    @PutMapping("/{shoppingCartId}/products/{name}")
    public ResponseEntity<GeneralResponse<Void>> addProductToCart(@PathVariable String shoppingCartId, @PathVariable String name, @RequestParam int quantity) {
        service.addProductToCart(name, quantity, shoppingCartId);
        return ResponseEntity.ok(GeneralResponse.success(null, "Product Added Successfully"));
    }

    @DeleteMapping("/{shoppingCartId}/products/{productId}")
    public ResponseEntity<GeneralResponse<Void>> removeProductFromCart(@PathVariable String shoppingCartId, @PathVariable String productId) {
        service.removeProductFromCart(productId, shoppingCartId);
        return ResponseEntity.ok(GeneralResponse.success(null, "Product removed successfully"));
    }

    @PutMapping("/{shoppingCartId}/products/{productId}/take-out")
    public ResponseEntity<GeneralResponse<Void>> takeOutProductQuantity(@PathVariable String shoppingCartId, @PathVariable String productId, @RequestParam int quantity) {
        service.takeOutProductQuantity(productId, quantity, shoppingCartId);
        return ResponseEntity.ok(GeneralResponse.success(null, "Product quantity updated successfully"));
    }

    @GetMapping("/{shoppingCartId}/total")
    public ResponseEntity<GeneralResponse<Integer>> getCartTotal(@PathVariable String shoppingCartId) {
        int total = service.getCartTotal(shoppingCartId);
        return ResponseEntity.ok(GeneralResponse.success(total, "Cart total calculated successfully"));
    }
}
