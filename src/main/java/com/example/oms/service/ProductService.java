package com.example.oms.service;

import com.example.oms.domain.entity.Product;
import com.example.oms.domain.repository.ProductRepository;
import com.example.oms.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository repo;

    public Page<Product> filter(String name, Double minPrice, Double maxPrice, Pageable pageable) {
        Specification<Product> spec = Specification.where(null);
        if (name != null && !name.isEmpty()) {
            spec = spec.and((root, q, cb) -> cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%"));
        }
        if (minPrice != null) {
            spec = spec.and((root, q, cb) -> cb.ge(root.get("price"), minPrice));
        }
        if (maxPrice != null) {
            spec = spec.and((root, q, cb) -> cb.le(root.get("price"), maxPrice));
        }
        return repo.findAll(spec, pageable);
    }

    public Product get(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found")); }
    public Product create(Product p) {
        if (p.getStock() == null || p.getStock() < 0) p.setStock(0);
        return repo.save(p);
    }
    public Product update(Long id, Product p) {
        Product db = get(id);
        db.setName(p.getName()); db.setDescription(p.getDescription()); db.setPrice(p.getPrice()); db.setStock(p.getStock());
        return repo.save(db);
    }
    public void delete(Long id) { repo.deleteById(id); }
}
