package co.com.bancolombia.mongo.mapper;

import co.com.bancolombia.model.shipment.Shipment;
import co.com.bancolombia.model.shipment.ShipmentStatus;
import co.com.bancolombia.mongo.data.ShipmentData;
import org.springframework.stereotype.Component;

@Component
public class ShipmentMapper {

    public Shipment toEntity(ShipmentData data) {
        return new Shipment(
                data.getId(),
                ShipmentStatus.valueOf(data.getStatus()),
                data.getCreatedAt() != null ? java.time.LocalDateTime.parse(data.getCreatedAt()) : null,
                data.getDeliveryDate() != null ? java.time.LocalDateTime.parse(data.getDeliveryDate()) : null,
                data.getDescription());
    }

    public ShipmentData toData(Shipment entity) {
        return new ShipmentData(
                entity.getId(),
                entity.getStatus().name(),
                entity.getDescription(),
                entity.getCreatedAt() != null ? entity.getCreatedAt().toString() : null,
                entity.getDeliveryDate() != null ? entity.getDeliveryDate().toString() : null);
    }
}
