package com.example.oms.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class InvoiceDTO {
    private Long orderId;
    private String invoiceNumber;
    private BigDecimal totalAmount;
}
