package pl.alex.notification.adapter.in.kafka;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;
import pl.alex.notification.application.CreateOrderCommand;
import pl.alex.notification.application.CreateOrderHandler;
import pl.alex.notification.domain.Order;
import pl.alex.notification.domain.OrderCreatedEvent;
import pl.alex.notification.utils.ObjectMapperProvider;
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
    public void handle(@Payload String orderCreatedEvent,
                       @Header(value = "messageId", required = true) String messageId,
                       @Header(value = KafkaHeaders.RECEIVED_KEY, required = true) String messageKey) {

        log.debug("Received a new event: {}", orderCreatedEvent);
        log.debug("Received messageId: {}", messageId);
        log.debug("Received messageKey: {}", messageKey);

        val order = Order.from(objectMapper.readValue(orderCreatedEvent, OrderCreatedEvent.class));
        createOrderHandler.handle(CreateOrderCommand.builder()
                .order(order)
                .messageId(messageId)
                .build());
    }

}
