package com.example.oms.service;

import com.example.oms.domain.entity.Customer;
import com.example.oms.domain.repository.CustomerRepository;
import com.example.oms.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository repo;

    public List<Customer> list() { return repo.findAll(); }
    public Customer get(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Customer not found")); }
    public Customer create(Customer c) { return repo.save(c); }
    public Customer update(Long id, Customer c) {
        Customer db = get(id);
        db.setName(c.getName()); db.setEmail(c.getEmail()); db.setMobile(c.getMobile());
        return repo.save(db);
    }
    public void delete(Long id) { repo.deleteById(id); }
}
