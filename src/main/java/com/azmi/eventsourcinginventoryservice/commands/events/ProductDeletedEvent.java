package com.azmi.eventsourcinginventoryservice.commands.events;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ProductDeletedEvent {
    private String id;
}
