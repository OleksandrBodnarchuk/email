package pl.alex.email.domain.event;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import pl.alex.email.domain.OrderStatus;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class OrderCreatedEvent {
    private UUID id;
    private String name;
    private BigDecimal price;
    private Integer quantity;
    private OrderStatus status;

}
