package co.com.bancolombia.model.shipment;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ShipmentTest {

    @Test
    void shouldCreateShipment() {
        Shipment shipment = new Shipment("123", "Test Shipment");
        Assertions.assertEquals(ShipmentStatus.CREATED, shipment.getStatus());
        Assertions.assertNotNull(shipment.getCreatedAt());
        Assertions.assertEquals("Test Shipment", shipment.getDescription());
    }

    @Test
    void shouldDispatchShipment() {
        Shipment shipment = new Shipment("123", "Test");
        shipment.dispatch();
        Assertions.assertEquals(ShipmentStatus.IN_TRANSIT, shipment.getStatus());
    }

    @Test
    void shouldDeliverShipment() {
        Shipment shipment = new Shipment("123", "Test");
        shipment.dispatch();
        shipment.deliver();
        Assertions.assertEquals(ShipmentStatus.DELIVERED, shipment.getStatus());
        Assertions.assertNotNull(shipment.getDeliveryDate());
    }

    @Test
    void shouldFailDispatchIfNotCreated() {
        Shipment shipment = new Shipment("123", "Test");
        shipment.dispatch();

        Assertions.assertThrows(IllegalStateException.class, () -> shipment.dispatch());
    }

    @Test
    void shouldFailDeliverIfNotInTransit() {
        Shipment shipment = new Shipment("123", "Test");

        Assertions.assertThrows(IllegalStateException.class, () -> shipment.deliver());
    }

    @Test
    void shouldMarkException() {
        Shipment shipment = new Shipment("123", "Test");
        shipment.dispatch();
        shipment.markException();
        Assertions.assertEquals(ShipmentStatus.EXCEPTION, shipment.getStatus());
    }

    @Test
    void shouldFailExceptionIfDelivered() {
        Shipment shipment = new Shipment("123", "Test");
        shipment.dispatch();
        shipment.deliver();

        Assertions.assertThrows(IllegalStateException.class, () -> shipment.markException());
    }
}
