package pl.alex.email.adapter.out.persistence;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pl.alex.email.application.ports.out.OrderRepositoryPort;
import pl.alex.email.domain.Order;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Slf4j
@Service
public class InMemOrderRepositoryAdapter implements OrderRepositoryPort {

    public static final Map<UUID, Order> ORDER_HASHMAP = new HashMap<>();

    @Override
    public void save(Order order) {
        log.info("Saving order {}", order);
        ORDER_HASHMAP.put(order.getId(), order);
        log.info("Total orders: {}", ORDER_HASHMAP.size());
    }
}
