package com.example.oms.service;

import com.example.oms.domain.entity.*;
import com.example.oms.domain.enums.OrderStatus;
import com.example.oms.domain.repository.*;
import com.example.oms.dto.OrderCreateRequest;
import com.example.oms.exception.ResourceNotFoundException;
import com.example.oms.exception.ValidationException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepo;
    private final OrderItemRepository itemRepo;
    private final CustomerRepository customerRepo;
    private final ProductRepository productRepo;
    private final InvoiceService invoiceService;

    @Transactional
    public Order create(OrderCreateRequest req) {
        Customer customer = customerRepo.findById(req.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
        Order order = new Order();
        order.setCustomer(customer);
        order.setStatus(com.example.oms.domain.enums.OrderStatus.NEW);
        order = orderRepo.save(order);

        BigDecimal total = BigDecimal.ZERO;
        for (OrderCreateRequest.Item itemReq : req.getItems()) {
            Product product = productRepo.findById(itemReq.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
            if (product.getStock() < itemReq.getQuantity()) {
                throw new ValidationException("Insufficient stock for product id " + product.getId());
            }
            product.setStock(product.getStock() - itemReq.getQuantity());
            productRepo.save(product);

            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(product);
            item.setQuantity(itemReq.getQuantity());
            item.setUnitPrice(product.getPrice());
            itemRepo.save(item);

            total = total.add(product.getPrice().multiply(BigDecimal.valueOf(itemReq.getQuantity())));
            order.getItems().add(item);
        }
        return orderRepo.save(order);
    }

    public List<Order> list() { return orderRepo.findAll(); }

    public Order get(Long id) { return orderRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order not found")); }

    @Transactional
    public Order updateStatus(Long id, OrderStatus status) {
        Order order = get(id);
        order.setStatus(status);
        order = orderRepo.save(order);
        if (status == OrderStatus.COMPLETED) {
            BigDecimal total = order.getItems().stream()
                    .map(i -> i.getUnitPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            invoiceService.createForOrder(order, total);
        }
        return order;
    }

    public List<Order> byCustomer(Long customerId) {
        Customer c = customerRepo.findById(customerId).orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
        return orderRepo.findByCustomer(c);
    }
}
