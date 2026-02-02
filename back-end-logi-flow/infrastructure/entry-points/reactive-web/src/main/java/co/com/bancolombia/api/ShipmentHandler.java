package co.com.bancolombia.api;

import co.com.bancolombia.model.shipment.Shipment;
import co.com.bancolombia.usecase.shipment.ChangeShipmentStatusUseCase;
import co.com.bancolombia.usecase.shipment.CreateShipmentUseCase;
import co.com.bancolombia.usecase.shipment.GetShipmentsUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class ShipmentHandler {

    private final GetShipmentsUseCase getShipmentsUseCase;
    private final CreateShipmentUseCase createShipmentUseCase;
    private final ChangeShipmentStatusUseCase changeStatusUseCase;

    public Mono<ServerResponse> getAllShipments(ServerRequest request) {
        return ServerResponse.ok()
                .body(getShipmentsUseCase.findAll(), Shipment.class);
    }

    public Mono<ServerResponse> createShipment(ServerRequest request) {
        return request.bodyToMono(CreateShipmentRequest.class)
                .flatMap(req -> createShipmentUseCase.create(req.description()))
                .flatMap(shipment -> ServerResponse.ok().bodyValue(shipment))
                .onErrorResume(e -> ServerResponse.badRequest().bodyValue(e.getMessage()));
    }

    public Mono<ServerResponse> dispatchShipment(ServerRequest request) {
        String id = request.pathVariable("id");
        return changeStatusUseCase.dispatch(id)
                .flatMap(shipment -> ServerResponse.ok().bodyValue(shipment))
                .onErrorResume(e -> ServerResponse.badRequest().bodyValue(e.getMessage()));
    }

    public Mono<ServerResponse> deliverShipment(ServerRequest request) {
        String id = request.pathVariable("id");
        return changeStatusUseCase.deliver(id)
                .flatMap(shipment -> ServerResponse.ok().bodyValue(shipment))
                .onErrorResume(e -> ServerResponse.badRequest().bodyValue(e.getMessage()));
    }

    public Mono<ServerResponse> reportException(ServerRequest request) {
        String id = request.pathVariable("id");
        return changeStatusUseCase.reportException(id)
                .flatMap(shipment -> ServerResponse.ok().bodyValue(shipment))
                .onErrorResume(e -> ServerResponse.badRequest().bodyValue(e.getMessage()));
    }

    public Mono<ServerResponse> updateShipmentStatus(ServerRequest request) {
        String id = request.pathVariable("id");
        return request.bodyToMono(UpdateStatusRequest.class)
                .flatMap(req -> {
                    return switch (req.status()) {
                        case "IN_TRANSIT" -> changeStatusUseCase.dispatch(id);
                        case "DELIVERED" -> changeStatusUseCase.deliver(id);
                        case "EXCEPTION" -> changeStatusUseCase.reportException(id);
                        default -> Mono.error(new IllegalArgumentException("Invalid status: " + req.status()));
                    };
                })
                .flatMap(shipment -> ServerResponse.ok().bodyValue(shipment))
                .onErrorResume(e -> ServerResponse.badRequest().bodyValue(e.getMessage()));
    }

    record CreateShipmentRequest(String description) {
    }

    record UpdateStatusRequest(String status) {
    }
}
