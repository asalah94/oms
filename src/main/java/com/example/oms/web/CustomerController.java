package com.example.oms.web;

import com.example.oms.domain.entity.Customer;
import com.example.oms.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService service;

    @GetMapping
    public List<Customer> list() { return service.list(); }

    @GetMapping("/{id}")
    public Customer get(@PathVariable Long id) { return service.get(id); }

    @PostMapping
    public ResponseEntity<Customer> create(@RequestBody @Valid Customer c) { return ResponseEntity.ok(service.create(c)); }

    @PutMapping("/{id}")
    public Customer update(@PathVariable Long id, @RequestBody @Valid Customer c) { return service.update(id, c); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
