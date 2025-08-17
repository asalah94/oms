package com.example.oms.web;

import com.example.oms.domain.entity.Invoice;
import com.example.oms.domain.entity.Order;
import com.example.oms.domain.repository.InvoiceRepository;
import com.example.oms.domain.repository.OrderRepository;
import com.example.oms.dto.InvoiceDTO;
import com.example.oms.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/invoices")
@RequiredArgsConstructor
public class InvoiceController {
    private final InvoiceRepository invoiceRepo;
    private final OrderRepository orderRepo;

    @GetMapping("/by-order/{orderId}")
    public InvoiceDTO getByOrder(@PathVariable Long orderId) {
        Order order = orderRepo.findById(orderId).orElseThrow(() -> new ResourceNotFoundException("Order not found"));
        Invoice invoice = invoiceRepo.findByOrder(order).orElseThrow(() -> new ResourceNotFoundException("Invoice not found"));
        return new InvoiceDTO(order.getId(), invoice.getInvoiceNumber(), invoice.getTotalAmount());
    }
}
