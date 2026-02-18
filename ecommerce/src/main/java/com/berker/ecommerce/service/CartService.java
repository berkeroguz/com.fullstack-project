package com.berker.ecommerce.service;

import com.berker.ecommerce.model.Cart;
import com.berker.ecommerce.model.CartItem;
import com.berker.ecommerce.model.Product;
import com.berker.ecommerce.repository.CartRepository;
import com.berker.ecommerce.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    public CartService(CartRepository cartRepository, ProductRepository productRepository) {
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
    }

    public Cart getCartByUserId(Long userId) {
        Cart cart = cartRepository.findByUserId(userId);
        if (cart == null) {
            // Sepet yoksa yeni oluştur
            cart = new Cart();
            cart.setUserId(userId);
            cartRepository.save(cart);
        }
        return cart;
    }

    public Cart addToCart(Long userId, Long productId, int quantity) {
        Cart cart = getCartByUserId(userId);
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Ürün bulunamadı!"));

        // Sepette bu ürün daha önce var mı kontrol et
        Optional<CartItem> existingItem = cart.getItems().stream()
                .filter(item -> item.getProduct().getId().equals(productId))
                .findFirst();

        if (existingItem.isPresent()) {
            // Varsa adedini artır
            CartItem item = existingItem.get();
            item.setQuantity(item.getQuantity() + quantity);
        } else {
            // Yoksa yeni kalem oluştur
            CartItem newItem = new CartItem();
            newItem.setProduct(product);
            newItem.setQuantity(quantity);
            newItem.setPrice(product.getPrice());
            newItem.setCart(cart);
            cart.getItems().add(newItem);
        }

        // Toplam fiyatı hesapla
        double total = 0;
        for (CartItem item : cart.getItems()) {
            total += item.getPrice() * item.getQuantity();
        }
        cart.setTotalPrice(total);

        return cartRepository.save(cart);
    }

    // Sepetten ürün silme
    public Cart removeFromCart(Long userId, Long productId) {
        Cart cart = getCartByUserId(userId);

        // Ürünü listeden sil
        cart.getItems().removeIf(item -> item.getProduct().getId().equals(productId));

        // Fiyatı tekrar hesapla
        double total = 0;
        for (CartItem item : cart.getItems()) {
            total += item.getPrice() * item.getQuantity();
        }
        cart.setTotalPrice(total);

        return cartRepository.save(cart);
    }
    // CartService.java içine eklenecek:

    public void clearCart(Long userId) {
        Cart cart = getCartByUserId(userId);
        cart.getItems().clear(); // Listeyi temizle
        cart.setTotalPrice(0);
        cartRepository.save(cart); // Güncel halini kaydet
    }
}