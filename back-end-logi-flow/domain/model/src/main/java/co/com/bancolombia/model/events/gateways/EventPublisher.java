package co.com.bancolombia.model.events.gateways;

import co.com.bancolombia.model.shipment.TrackingEvent;
import reactor.core.publisher.Mono;

public interface EventPublisher {
    Mono<Void> publish(TrackingEvent event);
}
