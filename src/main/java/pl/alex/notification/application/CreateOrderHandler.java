package pl.alex.notification.application;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.alex.notification.application.ports.out.OrderRepositoryPort;
import pl.alex.notification.application.ports.out.ProcessedMessageRepositoryPort;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class CreateOrderHandler {

    OrderRepositoryPort orderRepositoryPort;
    ProcessedMessageRepositoryPort processedMessageRepositoryPort;

    @Transactional
    public void handle(CreateOrderCommand command) {
        if (!processedMessageRepositoryPort.markAsProcessed(command.messageId())) {
            log.debug("Message {} already processed", command.messageId());
            return;
        }
        orderRepositoryPort.save(command.order());
    }
}
