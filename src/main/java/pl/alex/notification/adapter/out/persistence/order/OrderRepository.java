package pl.alex.notification.adapter.out.persistence.order;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.alex.notification.adapter.out.persistence.order.entity.OrderEntity;

import java.util.UUID;

public interface OrderRepository extends JpaRepository<OrderEntity, UUID> {
}
