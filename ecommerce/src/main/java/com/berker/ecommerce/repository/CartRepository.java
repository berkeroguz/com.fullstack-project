package com.berker.ecommerce.repository;

import com.berker.ecommerce.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
    // Kullanıcının sepetini bulmak için:
    Cart findByUserId(Long userId);
}