package pl.alex.notification.application;

import lombok.Builder;
import pl.alex.notification.domain.Order;

@Builder
public record CreateOrderCommand(Order order, String messageId) {
}
