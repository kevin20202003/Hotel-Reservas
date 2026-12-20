package com.uti.svcreservations.client;

import com.uti.svcreservations.dto.RoomResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Duration;

/**
 * Cliente de svc-rooms usando WebClient (reactivo y no bloqueante).
 *
 * A diferencia de RestTemplate, WebClient devuelve un Mono (respuesta futura).
 * Como este servicio usa Spring MVC, se llama a .block() para esperar el resultado.
 * Comparte el mismo Circuit Breaker y Retry ("roomsService") que RoomsRestTemplateClient.
 */
@Slf4j
@Component
public class RoomsWebClient {

    private static final String ROOMS_SERVICE = "roomsService";

    @Autowired
    private WebClient webClient;

    /**
     * GET /api/v1/rooms/{id} - Obtiene los datos de la habitacion para enriquecer la respuesta.
     */
    @CircuitBreaker(name = ROOMS_SERVICE)
    @Retry(name = ROOMS_SERVICE, fallbackMethod = "getRoomByIdFallback")
    public RoomResponse getRoomById(Long roomId) {
        log.info("[WebClient] Getting room {} from svc-rooms", roomId);
        return webClient.get()
                .uri("/api/v1/rooms/{id}", roomId)
                .retrieve()
                .bodyToMono(RoomResponse.class)
                .block(Duration.ofSeconds(3));
    }

    /**
     * Fallback de getRoomById: devuelve el mensaje 'Room information temporarily unavailable'.
     */
    public RoomResponse getRoomByIdFallback(Long roomId, Throwable ex) {
        log.warn("[WebClient] Fallback getRoomById for room {}: {}", roomId, ex.getMessage());
        return RoomResponse.builder()
                .id(roomId)
                .roomNumber(RoomsRestTemplateClient.ROOM_UNAVAILABLE_MESSAGE)
                .build();
    }
}
