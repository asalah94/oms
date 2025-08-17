package com.example.oms.domain.repository;

import com.example.oms.domain.entity.Customer;
import com.example.oms.domain.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByCustomer(Customer customer);
}
