package com.uti.svcreservations.exception;

/**
 * Se lanza cuando un recurso no existe. Se responde con 404 Not Found.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
