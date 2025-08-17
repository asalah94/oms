package com.example.oms.web;

import com.example.oms.domain.entity.Order;
import com.example.oms.domain.enums.OrderStatus;
import com.example.oms.dto.OrderCreateRequest;
import com.example.oms.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService service;

    @GetMapping
    public List<Order> list() { return service.list(); }

    @GetMapping("/{id}")
    public Order get(@PathVariable Long id) { return service.get(id); }

    @PostMapping
    public ResponseEntity<Order> create(@RequestBody @Valid OrderCreateRequest req) { return ResponseEntity.ok(service.create(req)); }

    @PatchMapping("/{id}/status")
    public Order updateStatus(@PathVariable Long id, @RequestParam OrderStatus status) { return service.updateStatus(id, status); }

    @GetMapping("/by-customer/{customerId}")
    public List<Order> byCustomer(@PathVariable Long customerId) { return service.byCustomer(customerId); }
}
