package com.example.oms.domain.repository;

import com.example.oms.domain.entity.Invoice;
import com.example.oms.domain.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
    Optional<Invoice> findByOrder(Order order);
}
