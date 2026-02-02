package co.com.bancolombia.mongo.data;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "shipment")
@NoArgsConstructor
public class ShipmentData {

    @Id
    private String id;
    private String status;
    private String description;
    private String createdAt;
    private String deliveryDate;

    public ShipmentData(String id, String status, String description, String createdAt, String deliveryDate) {
        this.id = id;
        this.status = status;
        this.description = description;
        this.createdAt = createdAt;
        this.deliveryDate = deliveryDate;
    }
}
