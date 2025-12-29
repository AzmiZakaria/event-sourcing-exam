package com.azmi.orderservice.commands.dtos;

import com.azmi.orderservice.commands.enums.OrderStatus;

public record ChangeOrderStatusRequestDTO(
        OrderStatus status
) {
}
