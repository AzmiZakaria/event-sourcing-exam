package com.azmi.orderservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter
@AllArgsConstructor
public class CancelOrderCommand {
    @TargetAggregateIdentifier
    private String id;
}
