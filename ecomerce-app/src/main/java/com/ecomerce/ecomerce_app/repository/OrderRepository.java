package com.ecomerce.ecomerce_app.repository;

import com.ecomerce.ecomerce_app.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository  extends JpaRepository<Order, Long> {
}
