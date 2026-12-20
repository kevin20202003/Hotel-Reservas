package com.uti.svcrooms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Microservicio svc-rooms: gestiona el catalogo de habitaciones del hotel y su disponibilidad.
 * Es el proveedor de informacion para svc-reservations.
 */
@SpringBootApplication
public class SvcRoomsApplication {

    public static void main(String[] args) {
        SpringApplication.run(SvcRoomsApplication.class, args);
    }

}
