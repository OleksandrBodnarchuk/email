package pl.alex.email.domain;

import lombok.Data;
import lombok.Value;
import pl.alex.email.domain.event.OrderCreatedEvent;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Value
public class Order {

    UUID id;
    String name;
    BigDecimal price;
    Integer quantity;
    OrderStatus status;

    public static Order from(OrderCreatedEvent orderCreatedEvent) {
        return new Order(orderCreatedEvent.getId(),
                orderCreatedEvent.getName(),
                orderCreatedEvent.getPrice(),
                orderCreatedEvent.getQuantity(),
                orderCreatedEvent.getStatus()
        );
    }
}
