package co.com.bancolombia.api;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class ShipmentRouter {

    @Bean
    public RouterFunction<ServerResponse> shipmentRoutes(ShipmentHandler handler) {
        return route(GET("/api/shipments"), handler::getAllShipments)
                .andRoute(POST("/api/shipments"), handler::createShipment)
                .andRoute(PATCH("/api/shipments/{id}/status"), handler::updateShipmentStatus)
                .andRoute(POST("/api/shipments/{id}/dispatch"), handler::dispatchShipment)
                .andRoute(POST("/api/shipments/{id}/deliver"), handler::deliverShipment)
                .andRoute(POST("/api/shipments/{id}/exception"), handler::reportException);
    }
}
