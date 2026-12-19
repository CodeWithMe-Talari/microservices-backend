package com.orderservice.record;

import java.math.BigDecimal;

public record OrderResponse(
        int orderId,
        Long productId,
        String status,
        Integer quantity,
        BigDecimal totalPrice

) {
}
