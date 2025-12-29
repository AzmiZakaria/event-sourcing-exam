package com.azmi.orderservice.model;

import java.math.BigDecimal;

public record OrderLine(
        String id,
        String productId,
        int quantity,
        BigDecimal unitPrice,
        BigDecimal discount
) {
    public BigDecimal getTotalPrice() {
        BigDecimal total = unitPrice.multiply(BigDecimal.valueOf(quantity));
        return total.subtract(discount);
    }
}
