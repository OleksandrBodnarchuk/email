package pl.alex.email.application;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import pl.alex.email.application.ports.out.OrderRepositoryPort;
import pl.alex.email.domain.Order;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class CreateOrderHandler {

    OrderRepositoryPort orderRepositoryPort;

    public void handle(Order order) {
        orderRepositoryPort.save(order);
    }

}
