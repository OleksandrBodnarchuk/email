package pl.alex.notification.adapter.out.persistence.processed;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.alex.notification.adapter.out.persistence.processed.entity.ProcessedMessageEntity;

import java.time.Instant;

public interface ProcessedMessageRepository extends JpaRepository<ProcessedMessageEntity, String> {


    @Modifying
    @Query(value = """
            insert into processed_messages(message_id, processed_at)
            values (:messageId, :processedAt)
            on conflict (message_id) do nothing
            """, nativeQuery = true)
    int insertIfAbsent(@Param("messageId") String messageId,
                       @Param("processedAt") Instant processedAt);

}
