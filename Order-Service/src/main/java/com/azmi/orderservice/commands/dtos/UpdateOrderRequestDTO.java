package com.azmi.orderservice.commands.dtos;

import java.time.LocalDateTime;

public record UpdateOrderRequestDTO(
        LocalDateTime deliveryDate,
        String deliveryAddress
) {
}
