package com.azmi.eventsourcinginventoryservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter
@AllArgsConstructor
public class DeleteProductCommand {
    @TargetAggregateIdentifier
    private String id;
}
