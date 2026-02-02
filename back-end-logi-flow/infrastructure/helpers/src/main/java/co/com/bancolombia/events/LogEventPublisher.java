package co.com.bancolombia.events;

import co.com.bancolombia.model.events.gateways.EventPublisher;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Slf4j
@Component
public class LogEventPublisher implements EventPublisher {

    @Override
    public <T> Mono<Void> publish(T event) {
        log.info("Event published: {}", event);
        return Mono.empty();
    }
}
