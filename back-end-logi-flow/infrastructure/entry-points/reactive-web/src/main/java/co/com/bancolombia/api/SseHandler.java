package co.com.bancolombia.api;

import co.com.bancolombia.model.events.gateways.EventPublisher;
import co.com.bancolombia.model.shipment.TrackingEvent;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Sinks;

@Component
public class SseHandler implements EventPublisher {

    private final Sinks.Many<TrackingEvent> sink;

    public SseHandler() {
        this.sink = Sinks.many().multicast().onBackpressureBuffer();
    }

    @Override
    public Mono<Void> publish(TrackingEvent event) {
        return Mono.fromRunnable(() -> sink.tryEmitNext(event));
    }

    public Mono<ServerResponse> streamEvents(ServerRequest request) {
        return ServerResponse.ok()
                .contentType(MediaType.TEXT_EVENT_STREAM)
                .body(sink.asFlux(), TrackingEvent.class);
    }
}
