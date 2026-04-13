package chethiya.com.kafkaproducer;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class KafkaProducerController {

    private final KafkaTemplate<String, RiderLocation> kafkaTemplate;

    @PostMapping("/send")
    public String sendMessage(@RequestParam String message) {

        RiderLocation location = new RiderLocation("rider123", 23.55, 44.55);
        kafkaTemplate.send("my-topic-4", location);
        return location.getRiderId();
    }
}
