package com.uti.svcreservations.exception;

/**
 * Se lanza desde el fallback de Resilience4j cuando svc-rooms no esta disponible.
 * Se responde con 503 Service Unavailable.
 */
public class ServiceUnavailableException extends RuntimeException {

    public ServiceUnavailableException(String message) {
        super(message);
    }
}
