package com.azmi.orderservice.commands.dtos;

import com.azmi.orderservice.model.OrderLine;

import java.time.LocalDateTime;
import java.util.List;

public record CreateOrderRequestDTO(
        String customerId,
        LocalDateTime orderDate,
        LocalDateTime deliveryDate,
        String deliveryAddress,
        List<OrderLine> orderLines
) {
}
