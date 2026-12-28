package com.orderservice.record;

import java.math.BigDecimal;

public record OrderResponse(
        Long orderId,
        Long productId,
        String status,
        Integer quantity,
        BigDecimal totalPrice

) {
}
