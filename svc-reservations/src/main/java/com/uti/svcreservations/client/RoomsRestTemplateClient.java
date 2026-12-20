package com.uti.svcreservations.client;

import com.uti.svcreservations.dto.AvailabilityResponse;
import com.uti.svcreservations.dto.RoomResponse;
import com.uti.svcreservations.exception.ResourceNotFoundException;
import com.uti.svcreservations.exception.ServiceUnavailableException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

/**
 * Cliente de svc-rooms usando RestTemplate (sincrono y bloqueante).
 *
 * Cada llamada esta protegida con Resilience4j:
 * - @Retry: si svc-rooms falla, reintenta hasta 3 veces con 2 s de espera.
 * - @CircuitBreaker: si fallan 3 de las ultimas 5 llamadas, el circuito se abre 10 s y
 *   las llamadas van directo al fallback sin esperar el timeout.
 * - fallbackMethod: metodo alternativo que se ejecuta cuando todo lo anterior falla.
 */
@Slf4j
@Component
public class RoomsRestTemplateClient {

    private static final String ROOMS_SERVICE = "roomsService";
    public static final String ROOM_UNAVAILABLE_MESSAGE = "Room information temporarily unavailable";

    @Autowired
    private RestTemplate restTemplate;

    @Value("${rooms.service.url}")
    private String roomsServiceUrl;

    /**
     * GET /api/v1/rooms/{id}/availability - Verifica la disponibilidad antes de crear una reserva.
     */
    @CircuitBreaker(name = ROOMS_SERVICE)
    @Retry(name = ROOMS_SERVICE, fallbackMethod = "checkAvailabilityFallback")
    public AvailabilityResponse checkAvailability(Long roomId) {
        log.info("[RestTemplate] Checking availability of room {} in svc-rooms", roomId);
        try {
            return restTemplate.getForObject(roomsServiceUrl + "/api/v1/rooms/{id}/availability",
                    AvailabilityResponse.class, roomId);
        } catch (HttpClientErrorException.NotFound ex) {
            throw new ResourceNotFoundException("Room not found with id: " + roomId);
        }
    }

    /**
     * Fallback de checkAvailability: sin disponibilidad confirmada no se puede crear la reserva,
     * por eso se responde 503 Service Unavailable.
     */
    public AvailabilityResponse checkAvailabilityFallback(Long roomId, Throwable ex) {
        if (ex instanceof ResourceNotFoundException notFound) {
            throw notFound; // la habitacion no existe: no es un fallo de svc-rooms
        }
        log.warn("[RestTemplate] Fallback checkAvailability for room {}: {}", roomId, ex.getMessage());
        throw new ServiceUnavailableException(
                "svc-rooms is temporarily unavailable. The reservation cannot be created, please try again later.");
    }

    /**
     * GET /api/v1/rooms/{id} - Obtiene los datos de la habitacion para enriquecer la respuesta.
     */
    @CircuitBreaker(name = ROOMS_SERVICE)
    @Retry(name = ROOMS_SERVICE, fallbackMethod = "getRoomByIdFallback")
    public RoomResponse getRoomById(Long roomId) {
        log.info("[RestTemplate] Getting room {} from svc-rooms", roomId);
        return restTemplate.getForObject(roomsServiceUrl + "/api/v1/rooms/{id}", RoomResponse.class, roomId);
    }

    /**
     * Fallback de getRoomById: la reserva se devuelve igual, pero con el mensaje
     * 'Room information temporarily unavailable' en lugar de los datos del cuarto.
     */
    public RoomResponse getRoomByIdFallback(Long roomId, Throwable ex) {
        log.warn("[RestTemplate] Fallback getRoomById for room {}: {}", roomId, ex.getMessage());
        return RoomResponse.builder()
                .id(roomId)
                .roomNumber(ROOM_UNAVAILABLE_MESSAGE)
                .build();
    }
}
