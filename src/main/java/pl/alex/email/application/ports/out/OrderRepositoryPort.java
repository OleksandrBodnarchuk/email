package pl.alex.email.application.ports.out;


import pl.alex.email.domain.Order;

public interface OrderRepositoryPort {
    void save(Order order);
}
