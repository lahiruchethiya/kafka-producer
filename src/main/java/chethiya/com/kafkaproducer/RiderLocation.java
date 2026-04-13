package chethiya.com.kafkaproducer;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serializable;

@Data
@AllArgsConstructor
public class RiderLocation implements Serializable{

    private String riderId;
    private double latitude;
    private double longitude;
}
