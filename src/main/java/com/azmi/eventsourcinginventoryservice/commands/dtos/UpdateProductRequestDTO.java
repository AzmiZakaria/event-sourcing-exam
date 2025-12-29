package com.azmi.eventsourcinginventoryservice.commands.dtos;

import com.azmi.eventsourcinginventoryservice.commands.enums.ProductStatus;

import java.math.BigDecimal;

public record UpdateProductRequestDTO(
        String name,
        BigDecimal price,
        int quantity,
        ProductStatus status
) {
}
