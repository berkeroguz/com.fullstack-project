package com.berker.ecommerce.repository;

import com.berker.ecommerce.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    // Bir kullanıcının tüm siparişlerini getir
    List<Order> findAllByUserId(Long userId);
}