package com.berker.ecommerce.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@Table(name = "orders") // "order" SQL'de özel kelime olduğu için tablo adını "orders" yapıyoruz.
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId; // Siparişi veren kişi

    private LocalDateTime createDate; // Ne zaman verildi?

    private double totalPrice; // Toplam tutar

    private String status; // "Hazırlanıyor", "Kargoda" vs.

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> items;
}