package com.orderservice.record;

import java.math.BigDecimal;

public record OrderRequest(
        Long id,
        String status,
        Integer quantity,
        BigDecimal totalPrice,
        Long productId
) {
}
