package pl.alex.notification.domain;

import lombok.Builder;
import lombok.Data;
import lombok.Value;

import java.math.BigDecimal;

@Data
@Value
@Builder
public class Order {

    String name;
    BigDecimal price;
    Integer quantity;
    OrderStatus status;

    public static Order from(OrderCreatedEvent orderCreatedEvent) {
        return new Order(orderCreatedEvent.getName(),
                orderCreatedEvent.getPrice(),
                orderCreatedEvent.getQuantity(),
                orderCreatedEvent.getStatus()
        );
    }
}
