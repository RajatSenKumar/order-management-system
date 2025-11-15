package com.assignment.ordermanagementsystem.dto;

import lombok.Data;

import java.util.List;

@Data
public class OrderRequest {
    private Long customerId;
    private List<ProductOrder> products;

    @Data
    public static class ProductOrder {
        private Long productId;
        private Integer quantity;
    }
}