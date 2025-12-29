package com.azmi.eventsourcinginventoryservice.commands.Controller;

import com.azmi.eventsourcinginventoryservice.commands.commands.*;
import com.azmi.eventsourcinginventoryservice.commands.dtos.*;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/commands/products")
public class InventoryCommandController {
    private final EventStore eventStore;
    private final CommandGateway commandGateway;

    public InventoryCommandController(EventStore eventStore, CommandGateway commandGateway) {
        this.eventStore = eventStore;
        this.commandGateway = commandGateway;
    }

    @PostMapping("/create")
    public CompletableFuture<String> createProduct(@RequestBody CreateProductRequestDTO request) {
        return commandGateway.send(new CreateProductCommand(
                UUID.randomUUID().toString(),
                request.name(),
                request.price(),
                request.quantity(),
                request.status(),
                request.categoryId(),
                request.categoryName(),
                request.categoryDescription()
        ));
    }
    @PutMapping("/{id}")
    public CompletableFuture<String> updateProduct(
            @PathVariable String id,
            @RequestBody UpdateProductRequestDTO request) {
        return commandGateway.send(new UpdateProductCommand(
                id,
                request.name(),
                request.price(),
                request.quantity(),
                request.status()
        ));
    }
    @DeleteMapping("/{id}")
    public CompletableFuture<String> deleteProduct(@PathVariable String id) {
        return commandGateway.send(new DeleteProductCommand(id));
    }
    @GetMapping("/events/{id}")
    public Stream eventStore(@PathVariable String id) {
        return eventStore.readEvents(id).asStream();
    }
}
