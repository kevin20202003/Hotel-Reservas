package com.uti.svcreservations.exception;

/**
 * Se lanza cuando no se cumple una regla de negocio. Se responde con 422 Unprocessable Entity.
 */
public class BussinessRuleException extends RuntimeException {

    public BussinessRuleException(String message) {
        super(message);
    }
}
