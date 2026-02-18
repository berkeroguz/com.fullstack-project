package com.berker.ecommerce.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity // 1. Bu sınıfın bir veritabanı tablosu olduğunu söylüyoruz.
// 2. Lombok: Getter, Setter, ToString metodlarını otomatik yazar (Kod kirliliğini önler).

@Data
public class Product {

    @Id // 3. Bu alanın "Primary Key" olduğunu belirtir.
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 4. ID otomatik artsın (1, 2, 3...)
    private Long id;

    private String name;
    private double price;
    private String description;
    private String imageUrl; // Ürün resmi için URL tutacağız

    @ManyToOne // Birçok ürün, TEK bir kategoriye bağlanabilir.
    @JoinColumn(name = "category_id") // Veritabanında bu ilişki için "category_id" diye kolon aç.
    private Category category;
}