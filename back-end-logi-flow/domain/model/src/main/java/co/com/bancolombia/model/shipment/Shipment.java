package co.com.bancolombia.model.shipment;

import java.time.LocalDateTime;

public class Shipment {

    private final String id;
    private ShipmentStatus status;
    private final LocalDateTime createdAt;
    private LocalDateTime deliveryDate;
    private String description;

    public Shipment(String id, String description) {
        this.id = id;
        this.description = description;
        this.status = ShipmentStatus.CREATED;
        this.createdAt = LocalDateTime.now();
    }

    public Shipment(String id, ShipmentStatus status, LocalDateTime createdAt, LocalDateTime deliveryDate,
            String description) {
        this.id = id;
        this.status = status;
        this.createdAt = createdAt;
        this.deliveryDate = deliveryDate;
        this.description = description;
    }

    public String getId() {
        return id;
    }

    public ShipmentStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getDeliveryDate() {
        return deliveryDate;
    }

    public String getDescription() {
        return description;
    }

    public void dispatch() {
        if (status != ShipmentStatus.CREATED) {
            throw new IllegalStateException("Shipment can only be dispatched from CREATED");
        }
        this.status = ShipmentStatus.IN_TRANSIT;
    }

    public void deliver() {
        if (status != ShipmentStatus.IN_TRANSIT) {
            throw new IllegalStateException("Shipment can only be delivered from IN_TRANSIT");
        }
        this.status = ShipmentStatus.DELIVERED;
        this.deliveryDate = LocalDateTime.now();
    }

    public void markException() {
        if (status == ShipmentStatus.DELIVERED) {
            throw new IllegalStateException("Delivered shipment cannot change state");
        }
        this.status = ShipmentStatus.EXCEPTION;
    }
}
