package com.berker.ecommerce.controller;

import com.berker.ecommerce.model.Cart;
import com.berker.ecommerce.service.CartService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    // Sepeti Görüntüle
    @GetMapping
    public Cart getCart() {
        // Şimdilik User ID = 1 (Berker)
        return cartService.getCartByUserId(1L);
    }

    // Sepete Ekle
    // Örnek URL: /api/cart/add?productId=1&quantity=1
    @PostMapping("/add")
    public Cart addToCart(@RequestParam Long productId, @RequestParam int quantity) {
        return cartService.addToCart(1L, productId, quantity);
    }

    // Sepetten Çıkar
    // Örnek URL: /api/cart/remove?productId=1
    @DeleteMapping("/remove")
    public Cart removeFromCart(@RequestParam Long productId) {
        return cartService.removeFromCart(1L, productId);
    }
}