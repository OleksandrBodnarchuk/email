package pl.alex.notification.adapter.out.persistence.order;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pl.alex.notification.adapter.out.persistence.order.entity.OrderEntity;
import pl.alex.notification.application.ports.out.OrderRepositoryPort;
import pl.alex.notification.domain.Order;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class JpaOrderRepositoryAdapter implements OrderRepositoryPort {

    OrderRepository orderRepository;

    @Override
    public void save(Order order) {
        log.info("Saving order {}", order);
        orderRepository.save(OrderEntity.from(order));
    }
}
