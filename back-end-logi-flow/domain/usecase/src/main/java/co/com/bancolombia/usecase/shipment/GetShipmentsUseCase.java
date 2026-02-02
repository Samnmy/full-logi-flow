package co.com.bancolombia.usecase.shipment;

import co.com.bancolombia.model.shipment.Shipment;
import co.com.bancolombia.model.shipment.gateways.ShipmentRepository;
import reactor.core.publisher.Flux;

public class GetShipmentsUseCase {
    private final ShipmentRepository repository;

    public GetShipmentsUseCase(ShipmentRepository repository) {
        this.repository = repository;
    }

    public Flux<Shipment> findAll() {
        return repository.findAll();
    }
}
