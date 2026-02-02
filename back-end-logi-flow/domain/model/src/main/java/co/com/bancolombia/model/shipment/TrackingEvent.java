package co.com.bancolombia.model.shipment;

import java.time.LocalDateTime;

public class TrackingEvent {
    private final String shipmentId;
    private final ShipmentStatus newStatus;
    private final LocalDateTime timestamp;
    private final String message;

    public TrackingEvent(String shipmentId, ShipmentStatus newStatus, String message) {
        this.shipmentId = shipmentId;
        this.newStatus = newStatus;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    public String getShipmentId() {
        return shipmentId;
    }

    public ShipmentStatus getNewStatus() {
        return newStatus;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getMessage() {
        return message;
    }
}
