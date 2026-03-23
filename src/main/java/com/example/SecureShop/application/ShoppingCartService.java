package com.example.SecureShop.application;

import com.example.SecureShop.infraestructure.persistence.entity.CartItemEntity;
import com.example.SecureShop.infraestructure.persistence.entity.ProductEntity;
import com.example.SecureShop.infraestructure.persistence.entity.ShoppingCartEntity;
import com.example.SecureShop.infraestructure.persistence.repository.ProductRepository;
import com.example.SecureShop.infraestructure.persistence.repository.ShoppingCartRepository;
import com.example.SecureShop.infraestructure.persistence.repository.mapper.ProductMapper;
import com.example.SecureShop.infraestructure.persistence.repository.mapper.ShoppingCartMapper;
import com.example.SecureShop.model.Product;
import com.example.SecureShop.model.ShoppingCart;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@AllArgsConstructor
public class ShoppingCartService {
    private ShoppingCartRepository repositoryCart;
    private ProductRepository repositoryProduct;
    private ShoppingCartMapper mapper;
    private ProductMapper productMapper;
    private ProductService productService;

    public List<ShoppingCart> getAll(){
        List<ShoppingCartEntity> list = repositoryCart.findAll();
        return list.stream().map(mapper::toDomain).toList();
    }

    @Transactional
    public ShoppingCart createCart(String name, int quantity){
        ProductEntity entity = repositoryProduct.findByName(name);
        Product toAddProduct = productMapper.toDomain(entity);

        productService.decreaseStock(toAddProduct.getProductId(), quantity);

        HashMap<String, Integer> item = new HashMap<>();
        item.put(toAddProduct.getProductId(), quantity);

        ShoppingCart newCart = new ShoppingCart(null, item);
        ShoppingCartEntity cartEntity = mapper.toEntity(newCart);
        repositoryCart.save(cartEntity);
        newCart.setShoppingCartId(cartEntity.getShoppingCartId().toString());

        return newCart;
    }

    @Transactional
    public void addProductToCart(String name, int quantity, String shoppingCartId){
        ProductEntity product = repositoryProduct.findByName(name);
        if (product == null) {
            throw new RuntimeException("Product not found");
        }

        Product pro = productMapper.toDomain(product);
        productService.decreaseStock(pro.getProductId(), quantity);

        ShoppingCartEntity cart = repositoryCart.findById(UUID.fromString(shoppingCartId)).orElseThrow(() -> new RuntimeException("Cart not found"));
        Optional<CartItemEntity> existingItem = cart.getItems()
                .stream()
                .filter(item -> item.getProduct().getProductId().equals(product.getProductId()))
                .findFirst();

        if (existingItem.isPresent()) {
            CartItemEntity item = existingItem.get();
            item.setQuantity(item.getQuantity() + quantity);
        } else {
            CartItemEntity newItem = new CartItemEntity();
            newItem.setCart(cart);
            newItem.setProduct(product);
            newItem.setQuantity(quantity);

            cart.getItems().add(newItem);
        }
        repositoryCart.save(cart);
    }

    @Transactional
    public void removeProductFromCart(String productId, String shoppingCartId) {
        UUID cartId = UUID.fromString(shoppingCartId);
        UUID prodId = UUID.fromString(productId);

        ShoppingCartEntity cart = repositoryCart.findById(cartId).orElseThrow(() -> new RuntimeException("Cart not found"));

        CartItemEntity itemToRemove = cart.getItems().stream()
                .filter(item -> item.getProduct().getProductId().equals(prodId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Product not in cart"));

        productService.increaseStock(productId, itemToRemove.getQuantity());

        cart.getItems().remove(itemToRemove);
        repositoryCart.save(cart);
    }

    @Transactional
    public void takeOutProductQuantity(String productId, int quantity, String shoppingCartId) {
        UUID cartId = UUID.fromString(shoppingCartId);
        UUID prodId = UUID.fromString(productId);

        ShoppingCartEntity cart = repositoryCart.findById(cartId).orElseThrow(() -> new RuntimeException("Cart not found"));

        CartItemEntity item = cart.getItems().stream()
                .filter(i -> i.getProduct().getProductId().equals(prodId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Product not in cart"));

        int newQuantity = item.getQuantity() - quantity;
        if (newQuantity > 0) {
            item.setQuantity(newQuantity);
            productService.increaseStock(productId, quantity);
        } else {
            productService.increaseStock(productId, item.getQuantity());
            cart.getItems().remove(item);
        }
        repositoryCart.save(cart);
    }

    public int getCartTotal(String shoppingCartId) {
        ShoppingCartEntity cart = repositoryCart.findById(UUID.fromString(shoppingCartId)).orElseThrow(() -> new RuntimeException("Cart not found"));

        int total = 0;
        for (CartItemEntity item : cart.getItems()) {
            int price = item.getProduct().getValue();
            int quantity = item.getQuantity();
            total += price * quantity;
        }
        return total;
    }
}
