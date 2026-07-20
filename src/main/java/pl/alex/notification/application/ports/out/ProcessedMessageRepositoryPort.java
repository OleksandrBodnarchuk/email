package pl.alex.notification.application.ports.out;

public interface ProcessedMessageRepositoryPort {

    boolean markAsProcessed(String messageId);

}
