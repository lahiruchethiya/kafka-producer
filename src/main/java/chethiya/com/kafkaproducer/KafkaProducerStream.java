package chethiya.com.kafkaproducer;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.support.MessageBuilder;
import org.springframework.messaging.Message;

import java.util.function.Supplier;

@Configuration
public class KafkaProducerStream {

    @Bean
    public Supplier<RiderLocation> sendRiderLocation() {
        return () -> {
            RiderLocation location = new RiderLocation("rider123", 45.5, 45.90);
            System.out.println(location.getRiderId());
            return location;
        };
    }


    @Bean
    public Supplier<Message<RiderLocation>> sendRiderLocation2() {
        return () -> {
            RiderLocation location = new RiderLocation("rider123", 45.5, 45.90);

            return MessageBuilder
                    .withPayload(location)
                    .setHeader("kafka_messageKey", location.getRiderId()) // 🔥 KEY SET HERE
                    .build();
        };
    }


    @Bean
    public Supplier<RiderLocation> sendRiderStatus() {
        return () -> {
            RiderLocation location = new RiderLocation("rider123", 45.5, 45.90);
            System.out.println(location.getRiderId());
            return location;
        };
    }

}
