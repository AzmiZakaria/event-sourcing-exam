package com.azmi.orderservice.commands.events;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class OrderUpdatedEvent {
    private String id;
    private LocalDateTime deliveryDate;
    private String deliveryAddress;
}
