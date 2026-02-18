package com.berker.ecommerce.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product; // Hangi ürün?

    private int quantity; // Kaç tane?

    private double price; // Ürünün O ANKİ fiyatı (İndirim vs. olabilir)

    @ManyToOne
    @JoinColumn(name = "cart_id")
    @JsonIgnore // Sonsuz döngüyü engellemek için!
    private Cart cart; // Hangi sepete ait?
}