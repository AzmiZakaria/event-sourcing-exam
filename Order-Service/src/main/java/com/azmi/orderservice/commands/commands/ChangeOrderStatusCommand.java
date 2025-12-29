package com.azmi.orderservice.commands.commands;

import com.azmi.orderservice.commands.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter
@AllArgsConstructor
public class ChangeOrderStatusCommand {
    @TargetAggregateIdentifier
    private String id;
    private OrderStatus status;
}
