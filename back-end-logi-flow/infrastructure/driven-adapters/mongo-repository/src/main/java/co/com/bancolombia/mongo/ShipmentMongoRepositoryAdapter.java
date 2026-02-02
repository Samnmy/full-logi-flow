package co.com.bancolombia.mongo;

import co.com.bancolombia.model.shipment.Shipment;
import co.com.bancolombia.model.shipment.gateways.ShipmentRepository;
import co.com.bancolombia.mongo.mapper.ShipmentMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import co.com.bancolombia.model.shipment.gateways.ShipmentRepository;
import co.com.bancolombia.mongo.data.ShipmentData;
import co.com.bancolombia.mongo.helper.AdapterOperations;
import co.com.bancolombia.mongo.mapper.ShipmentMapper;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;

@Repository
public class ShipmentMongoRepositoryAdapter implements ShipmentRepository {

    private final MongoDBRepository repository;
    private final ShipmentMapper mapper;

    public ShipmentMongoRepositoryAdapter(MongoDBRepository repository, ShipmentMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Mono<Shipment> save(Shipment shipment) {
        return repository.save(mapper.toData(shipment))
                .map(mapper::toEntity);
    }

    @Override
    public Mono<Shipment> findById(String id) {
        return repository.findById(id)
                .map(mapper::toEntity);
    }

    @Override
    public Flux<Shipment> findAll() {
        return repository.findAll()
                .map(mapper::toEntity);
    }
}
