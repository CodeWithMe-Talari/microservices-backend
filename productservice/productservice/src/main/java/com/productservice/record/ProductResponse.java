package com.productservice.record;

import java.math.BigDecimal;

public record ProductResponse(Long id,
                              String status,
                              BigDecimal price,
                              Integer stock) {
}
