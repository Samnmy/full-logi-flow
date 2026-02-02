package co.com.bancolombia.usecase.shipment;

import co.com.bancolombia.model.shipment.Shipment;
import co.com.bancolombia.model.shipment.gateways.ShipmentRepository;
import reactor.core.publisher.Mono;

public class CreateShipmentUseCase {
    private final ShipmentRepository repository;

    public CreateShipmentUseCase(ShipmentRepository repository) {
        this.repository = repository;
    }

    public Mono<Shipment> create(String description) {
        String id = java.util.UUID.randomUUID().toString();
        Shipment shipment = new Shipment(id, description);
        return repository.save(shipment);
    }
}
