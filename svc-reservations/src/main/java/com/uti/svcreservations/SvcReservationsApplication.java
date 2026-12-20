package com.uti.svcreservations;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Microservicio svc-reservations: gestiona las reservas de los huespedes.
 * Es el consumidor: llama a svc-rooms por HTTP REST (RestTemplate y WebClient).
 */
@SpringBootApplication
public class SvcReservationsApplication {

    public static void main(String[] args) {
        SpringApplication.run(SvcReservationsApplication.class, args);
    }

}
