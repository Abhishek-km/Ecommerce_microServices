package com.ecomerce.ecomerce_app.repository;

import com.ecomerce.ecomerce_app.model.CartItem;
import com.ecomerce.ecomerce_app.model.Product;
import com.ecomerce.ecomerce_app.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    CartItem findByUserAndProduct(User user, Product product);

    void deleteByUserAndProduct(User user, Product product);

    List<CartItem> findByUser(User user);

    void deleteByUser(User user);
}
