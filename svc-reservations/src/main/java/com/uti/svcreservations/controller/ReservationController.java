package com.uti.svcreservations.controller;

import com.uti.svcreservations.dto.ReservationRequest;
import com.uti.svcreservations.dto.ReservationResponse;
import com.uti.svcreservations.service.ReservationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Endpoints REST de reservas. Los errores los maneja GlobalExceptionHandler (sin try/catch).
 */
@RestController
@RequestMapping("/api/v1/reservations")
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    /** POST /api/v1/reservations - Crea una reserva (201 Created). */
    @PostMapping
    public ResponseEntity<ReservationResponse> create(@Valid @RequestBody ReservationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reservationService.createReservation(request));
    }

    /** GET /api/v1/reservations/{id} - Obtiene una reserva con los datos del cuarto. */
    @GetMapping("/{id}")
    public ResponseEntity<ReservationResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(reservationService.getReservationById(id));
    }

    /** GET /api/v1/reservations/guest/{email} - Reservas de un huesped. */
    @GetMapping("/guest/{email}")
    public ResponseEntity<List<ReservationResponse>> findByEmail(@PathVariable String email) {
        return ResponseEntity.ok(reservationService.getReservationsByEmail(email));
    }

    /** PATCH /api/v1/reservations/{id}/checkout - Registra la salida del huesped. */
    @PatchMapping("/{id}/checkout")
    public ResponseEntity<ReservationResponse> checkout(@PathVariable Long id) {
        return ResponseEntity.ok(reservationService.checkout(id));
    }
}
