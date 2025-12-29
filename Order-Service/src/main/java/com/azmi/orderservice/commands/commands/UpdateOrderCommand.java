package com.azmi.orderservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class UpdateOrderCommand {
    @TargetAggregateIdentifier
    private String id;
    private LocalDateTime deliveryDate;
    private String deliveryAddress;
}
