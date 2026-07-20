package pl.alex.notification.application.ports.out;


import pl.alex.notification.domain.Order;

public interface OrderRepositoryPort {
    void save(Order order);
}
