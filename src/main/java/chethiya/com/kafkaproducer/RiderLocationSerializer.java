package chethiya.com.kafkaproducer;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.common.serialization.Serializer;


public class RiderLocationSerializer implements Serializer<RiderLocation> {

    private final ObjectMapper objectMapper = new ObjectMapper();

    public byte[] serialize(String topic, RiderLocation data) {
        try {
            if (data == null) return null;

            // Custom logic (example)
            data.setLatitude(999.99);
            data.setLongitude(888.88);

            return objectMapper.writeValueAsBytes(data);

        } catch (Exception e) {
            throw new RuntimeException("Error serializing RiderLocation", e);
        }
    }

}

