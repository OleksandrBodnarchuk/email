package pl.alex.email.adapter.in.kafka;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import pl.alex.email.application.CreateOrderHandler;
import pl.alex.email.domain.Order;
import pl.alex.email.domain.event.OrderCreatedEvent;
import pl.alex.email.utils.ObjectMapperProvider;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@Component
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@KafkaListener(
        topics = {"${kafka.topic.orders.name}"},
        containerFactory = "kafkaListenerContainerFactory",
        groupId = "${kafka.topic.orders.group-id}")
public class OrderCreatedConsumer {

    CreateOrderHandler createOrderHandler;
    ObjectMapper objectMapper = ObjectMapperProvider.getObjectMapper();

    @KafkaHandler
    public void handle(String orderCreatedEvent) {
        log.info("Received a new event: {}", orderCreatedEvent);
        createOrderHandler.handle(Order.from(objectMapper.readValue(orderCreatedEvent, OrderCreatedEvent.class)));
    }

}
