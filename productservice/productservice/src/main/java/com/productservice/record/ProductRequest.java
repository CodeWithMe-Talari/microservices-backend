package com.productservice.record;

import java.math.BigDecimal;

public record ProductRequest(
    String name,
    BigDecimal price,
    Integer stock
) {
}
