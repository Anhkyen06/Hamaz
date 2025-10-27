package com.yourcompany.ecommerce.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CartViewDto {
    private List<CartItemDetail> items;
    private BigDecimal totalPrice;

    @Data
    @Builder
    public static class CartItemDetail {
        private Long productId;
        private String productName;
        private int quantity;
        private BigDecimal price;
        private BigDecimal subtotal;
    }
}