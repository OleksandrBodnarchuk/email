package pl.alex.notification.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "kafka.consumer")
public class ConsumerConfiguration {

    private String bootstrapServers;
    private String groupId;
    private String trustedPackages;

    //    DLT
    private Integer dltRetryBackoffInterval;
    private Integer dltRetryMaxAttempts;

}