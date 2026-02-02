package co.com.bancolombia.mongo;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;

import co.com.bancolombia.mongo.data.ShipmentData;

public interface MongoDBRepository
        extends ReactiveMongoRepository<ShipmentData, String>, ReactiveQueryByExampleExecutor<ShipmentData> {
}
