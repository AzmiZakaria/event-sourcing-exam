package com.azmi.orderservice.commands.controllers;

import com.azmi.orderservice.commands.commands.*;
import com.azmi.orderservice.commands.dtos.*;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/commands/orders")
public class OrderCommandController {
    private final EventStore eventStore;
    private final CommandGateway commandGateway;

    public OrderCommandController(EventStore eventStore, CommandGateway commandGateway) {
        this.eventStore = eventStore;
        this.commandGateway = commandGateway;
    }

    @PostMapping("/create")
    public CompletableFuture<String> createOrder(@RequestBody CreateOrderRequestDTO request) {
        return commandGateway.send(new CreateOrderCommand(
                UUID.randomUUID().toString(),
                request.customerId(),
                request.orderDate(),
                request.deliveryDate(),
                request.deliveryAddress(),
                request.orderLines()
        ));
    }

    @PutMapping("/{id}")
    public CompletableFuture<String> updateOrder(
            @PathVariable String id,
            @RequestBody UpdateOrderRequestDTO request) {
        return commandGateway.send(new UpdateOrderCommand(
                id,
                request.deliveryDate(),
                request.deliveryAddress()
        ));
    }

    @PatchMapping("/{id}/status")
    public CompletableFuture<String> changeOrderStatus(
            @PathVariable String id,
            @RequestBody ChangeOrderStatusRequestDTO request) {
        return commandGateway.send(new ChangeOrderStatusCommand(
                id,
                request.status()
        ));
    }

    @PostMapping("/{id}/cancel")
    public CompletableFuture<String> cancelOrder(@PathVariable String id) {
        return commandGateway.send(new CancelOrderCommand(id));
    }

    @PostMapping("/{id}/lines")
    public CompletableFuture<String> addOrderLine(
            @PathVariable String id,
            @RequestBody AddOrderLineRequestDTO request) {
        return commandGateway.send(new AddOrderLineCommand(
                id,
                request.orderLine()
        ));
    }

    @GetMapping("/{id}/events")
    public Stream eventStore(@PathVariable String id) {
        return eventStore.readEvents(id).asStream();
    }
}
