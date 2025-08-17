package com.example.oms.service;

import com.example.oms.domain.entity.Invoice;
import com.example.oms.domain.entity.Order;
import com.example.oms.domain.repository.InvoiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InvoiceService {
    private final InvoiceRepository repo;

    public Invoice createForOrder(Order order, BigDecimal total) {
        if (repo.findByOrder(order).isPresent()) return repo.findByOrder(order).get();
        Invoice inv = new Invoice();
        inv.setOrder(order);
        inv.setTotalAmount(total);
        inv.setInvoiceNumber("INV-" + UUID.randomUUID().toString().substring(0,8).toUpperCase());
        return repo.save(inv);
    }
}
