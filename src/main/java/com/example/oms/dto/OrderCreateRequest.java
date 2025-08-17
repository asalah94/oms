package com.example.oms.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.List;

@Data
public class OrderCreateRequest {
    @NotNull
    private Long customerId;
    @NotNull
    private List<Item> items;

    @Data
    public static class Item {
        @NotNull
        private Long productId;
        @Min(1)
        private Integer quantity;
    }
}
