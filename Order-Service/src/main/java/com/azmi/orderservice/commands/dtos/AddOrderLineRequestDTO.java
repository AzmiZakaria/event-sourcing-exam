package com.azmi.orderservice.commands.dtos;

import com.azmi.orderservice.model.OrderLine;

public record AddOrderLineRequestDTO(
        OrderLine orderLine
) {
}
