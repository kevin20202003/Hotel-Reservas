package com.uti.svcreservations.exception;

/**
 * Se lanza cuando los datos de la peticion no son validos (por ejemplo, fechas). Se responde con 400.
 */
public class BadRequestException extends RuntimeException {

    public BadRequestException(String message) {
        super(message);
    }
}
