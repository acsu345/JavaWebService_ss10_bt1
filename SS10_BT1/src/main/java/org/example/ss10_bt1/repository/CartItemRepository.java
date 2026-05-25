package org.example.ss10_bt1.repository;

import org.example.ss10_bt1.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    @Query(" select ct from CartItem ct where ct.userId = :userId and ct.productId = :productId")
    Optional<CartItem> findByUserIdAndProductId(@Param("userId") String userId, @Param("productId") String productId);

    List<CartItem> findByUserId(String userId);
}
