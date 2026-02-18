package com.berker.ecommerce.repository;

import com.berker.ecommerce.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Buraya kod yazmamıza gerek yok!
    // JpaRepository sayesinde; save(), findAll(), findById(), delete() gibi
    // metodlar arka planda bizim için otomatik oluşturuldu.
    // SQL yazmak yok! :)

    // Spring Data JPA bu metot isminden SQL'i kendi yazar:
// SELECT * FROM Product WHERE category_id = ?
    List<Product> findByCategoryId(Long categoryId);

}