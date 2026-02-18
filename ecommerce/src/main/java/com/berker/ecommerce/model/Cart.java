package com.berker.ecommerce.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Şimdilik User tablomuz olmadığı için sadece ID tutuyoruz.
    // İleride burayı User user; diye bağlayacağız.
    private Long userId;

    // Sepetin içindeki ürünler listesi
    // mappedBy = "cart": CartItem sınıfındaki "cart" değişkeni bu ilişkiyi yönetiyor demek.
    // CascadeType.ALL: Sepeti silersem içindeki ürünler de silinsin.
    // orphanRemoval: Listeden bir ürünü çıkarırsam veritabanından da silinsin.
    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CartItem> items = new ArrayList<>();

    private double totalPrice;
}