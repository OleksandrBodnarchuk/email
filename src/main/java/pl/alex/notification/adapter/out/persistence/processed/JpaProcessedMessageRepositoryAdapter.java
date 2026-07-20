package pl.alex.notification.adapter.out.persistence.processed;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import pl.alex.notification.application.ports.out.ProcessedMessageRepositoryPort;

import java.time.Instant;

@Slf4j
@Component
@RequiredArgsConstructor
public class JpaProcessedMessageRepositoryAdapter implements ProcessedMessageRepositoryPort {

    private final ProcessedMessageRepository repository;

    @Override
    public boolean markAsProcessed(String messageId) {
        return repository.insertIfAbsent(messageId, Instant.now()) > 0;
    }

}