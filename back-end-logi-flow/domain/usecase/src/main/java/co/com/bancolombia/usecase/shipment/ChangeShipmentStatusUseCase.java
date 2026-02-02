package co.com.bancolombia.usecase.shipment;

import co.com.bancolombia.model.events.gateways.EventPublisher;
import co.com.bancolombia.model.shipment.Shipment;
import co.com.bancolombia.model.shipment.ShipmentStatus;
import co.com.bancolombia.model.shipment.TrackingEvent;
import co.com.bancolombia.model.shipment.gateways.ShipmentRepository;
import reactor.core.publisher.Mono;

public class ChangeShipmentStatusUseCase {
    private final ShipmentRepository repository;
    private final EventPublisher eventPublisher;

    public ChangeShipmentStatusUseCase(ShipmentRepository repository, EventPublisher eventPublisher) {
        this.repository = repository;
        this.eventPublisher = eventPublisher;
    }

    public Mono<Shipment> dispatch(String id) {
        return repository.findById(id)
                .map(shipment -> {
                    shipment.dispatch();
                    return shipment;
                })
                .flatMap(repository::save)
                .flatMap(this::publishEvent);
    }

    public Mono<Shipment> deliver(String id) {
        return repository.findById(id)
                .map(shipment -> {
                    shipment.deliver();
                    return shipment;
                })
                .flatMap(repository::save)
                .flatMap(this::publishEvent);
    }

    public Mono<Shipment> reportException(String id) {
        return repository.findById(id)
                .map(shipment -> {
                    shipment.markException();
                    return shipment;
                })
                .flatMap(repository::save)
                .flatMap(this::publishEvent);
    }

    private Mono<Shipment> publishEvent(Shipment shipment) {
        TrackingEvent event = new TrackingEvent(
                shipment.getId(),
                shipment.getStatus(),
                "Shipment status changed to " + shipment.getStatus());
        return eventPublisher.publish(event).thenReturn(shipment);
    }
}
