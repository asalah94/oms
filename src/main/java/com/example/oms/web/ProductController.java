package com.example.oms.web;

import com.example.oms.domain.entity.Product;
import com.example.oms.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService service;

    @GetMapping
    public Page<Product> filter(@RequestParam(required = false) String name,
                                @RequestParam(required = false) Double minPrice,
                                @RequestParam(required = false) Double maxPrice,
                                @RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "10") int size,
                                @RequestParam(defaultValue = "id,asc") String sort) {
        String[] s = sort.split(",");
        Sort sortObj = Sort.by(Sort.Direction.fromString(s.length>1 ? s[1] : "asc"), s[0]);
        Pageable pageable = PageRequest.of(page, size, sortObj);
        return service.filter(name, minPrice, maxPrice, pageable);
    }

    @GetMapping("/{id}")
    public Product get(@PathVariable Long id) { return service.get(id); }

    @PostMapping
    public ResponseEntity<Product> create(@RequestBody @Valid Product p) { return ResponseEntity.ok(service.create(p)); }

    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @RequestBody @Valid Product p) { return service.update(id, p); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
