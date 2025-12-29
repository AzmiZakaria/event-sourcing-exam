# Order-Service - Event Sourcing & CQRS

Microservice for managing orders using Event Sourcing and CQRS patterns with Axon Framework.

## Domain Model

### Order
- **ID**: Unique identifier
- **Customer ID**: Customer identifier
- **Order Date**: Date when order was created
- **Delivery Date**: Expected delivery date
- **Delivery Address**: Shipping address
- **Status**: OrderStatus enum (CREATED, ACTIVATED, CANCELED, SHIPPED, DELIVERED)
- **Order Lines**: List of order lines

### OrderLine
- **ID**: Unique identifier
- **Product ID**: Reference to product
- **Quantity**: Number of units
- **Unit Price**: Price per unit
- **Discount**: Discount amount

## Architecture

### CQRS Pattern
- **Command Side**: Handles write operations (create, update, cancel orders)
- **Query Side**: Handles read operations (to be implemented)

### Event Sourcing
All state changes are stored as events:
- `OrderCreatedEvent`
- `OrderUpdatedEvent`
- `OrderStatusChangedEvent`
- `OrderCanceledEvent`
- `OrderLineAddedEvent`

## Project Structure

```
src/main/java/com/azmi/orderservice/
├── model/
│   └── OrderLine.java                 # Order line record
│
├── commands/
│   ├── enums/
│   │   └── OrderStatus.java           # Order status enum
│   │
│   ├── commands/                      # Command objects
│   │   ├── CreateOrderCommand.java
│   │   ├── UpdateOrderCommand.java
│   │   ├── ChangeOrderStatusCommand.java
│   │   ├── CancelOrderCommand.java
│   │   └── AddOrderLineCommand.java
│   │
│   ├── events/                        # Event objects
│   │   ├── OrderCreatedEvent.java
│   │   ├── OrderUpdatedEvent.java
│   │   ├── OrderStatusChangedEvent.java
│   │   ├── OrderCanceledEvent.java
│   │   └── OrderLineAddedEvent.java
│   │
│   ├── aggregates/                    # Aggregate roots
│   │   └── OrderAggregate.java
│   │
│   ├── dtos/                          # Data Transfer Objects (Records)
│   │   ├── CreateOrderRequestDTO.java
│   │   ├── UpdateOrderRequestDTO.java
│   │   ├── ChangeOrderStatusRequestDTO.java
│   │   └── AddOrderLineRequestDTO.java
│   │
│   └── controllers/                   # REST controllers
│       └── OrderCommandController.java
```

## API Endpoints

### Command Side (Write Operations)

#### Create Order
```http
POST /commands/orders/create
Content-Type: application/json

{
  "customerId": "CUST-001",
  "orderDate": "2025-12-29T10:00:00",
  "deliveryDate": "2025-12-31T10:00:00",
  "deliveryAddress": "123 Main St, City",
  "orderLines": [
    {
      "id": "LINE-001",
      "productId": "PROD-001",
      "quantity": 2,
      "unitPrice": 100.00,
      "discount": 10.00
    }
  ]
}
```

#### Update Order
```http
PUT /commands/orders/{orderId}
Content-Type: application/json

{
  "deliveryDate": "2026-01-02T10:00:00",
  "deliveryAddress": "456 New St, City"
}
```

#### Change Order Status
```http
PATCH /commands/orders/{orderId}/status
Content-Type: application/json

{
  "status": "ACTIVATED"
}
```

#### Cancel Order
```http
POST /commands/orders/{orderId}/cancel
```

#### Add Order Line
```http
POST /commands/orders/{orderId}/lines
Content-Type: application/json

{
  "orderLine": {
    "id": "LINE-002",
    "productId": "PROD-002",
    "quantity": 1,
    "unitPrice": 50.00,
    "discount": 5.00
  }
}
```

#### Get Order Events
```http
GET /commands/orders/{orderId}/events
```

## Business Rules

### Order Creation
- Customer ID must not be null or empty
- Order must have at least one order line
- Delivery date cannot be before order date

### Order Updates
- Cannot update canceled orders
- Cannot update delivered orders
- Delivery date cannot be before order date

### Status Changes
- Cannot change status of canceled orders
- Cannot change status of delivered orders (except to DELIVERED)

### Order Cancellation
- Cannot cancel already canceled orders
- Cannot cancel delivered orders
- Cannot cancel shipped orders

### Adding Order Lines
- Can only add lines to CREATED or ACTIVATED orders

## Order Status Flow

```
CREATED → ACTIVATED → SHIPPED → DELIVERED
   ↓
CANCELED (only from CREATED or ACTIVATED)
```

## Technologies

- **Spring Boot 3.4.2**
- **Axon Framework 4.9.3** - Event Sourcing & CQRS
- **H2 Database** - In-memory database for event store
- **Lombok** - Reduce boilerplate code
- **Java 21** - Records for DTOs

## Configuration

### Database
- **URL**: `jdbc:h2:mem:orderdb`
- **Console**: http://localhost:8082/h2-console
- **Username**: sa
- **Password**: (empty)

### Server
- **Port**: 8082

### Axon Server
- **Host**: localhost:8124

## Running the Application

1. **Start Axon Server** (required for event store):
```bash
docker run -d --name axon-server -p 8024:8024 -p 8124:8124 axoniq/axonserver
```

2. **Build the application**:
```bash
mvn clean install
```

3. **Run the application**:
```bash
mvn spring-boot:run
```

4. **Access**:
   - API: http://localhost:8082
   - H2 Console: http://localhost:8082/h2-console
   - Axon Server UI: http://localhost:8024

## Testing with cURL

### Create an order
```bash
curl -X POST http://localhost:8082/commands/orders/create \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": "CUST-001",
    "orderDate": "2025-12-29T10:00:00",
    "deliveryDate": "2025-12-31T10:00:00",
    "deliveryAddress": "123 Main St, City",
    "orderLines": [
      {
        "id": "LINE-001",
        "productId": "PROD-001",
        "quantity": 2,
        "unitPrice": 100.00,
        "discount": 10.00
      }
    ]
  }'
```

### Change order status
```bash
curl -X PATCH http://localhost:8082/commands/orders/{orderId}/status \
  -H "Content-Type: application/json" \
  -d '{"status": "ACTIVATED"}'
```

## Next Steps

1. Implement Query Side (read model)
2. Add Order projections for querying
3. Implement integration with Inventory-Service
4. Add order validation with product availability
5. Implement event handlers for cross-service communication
6. Add security and authentication
7. Implement saga pattern for distributed transactions

## License

MIT
