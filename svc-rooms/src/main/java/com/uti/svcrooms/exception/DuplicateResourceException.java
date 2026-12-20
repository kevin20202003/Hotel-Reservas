package com.uti.svcrooms.exception;

/**
 * Se lanza cuando se intenta registrar un recurso que ya existe. Se responde con 409 Conflict.
 */
public class DuplicateResourceException extends RuntimeException {

    public DuplicateResourceException(String message) {
        super(message);
    }
}
