package com.uti.svcrooms.controller;

import com.uti.svcrooms.dto.AvailabilityResponse;
import com.uti.svcrooms.dto.AvailabilityUpdateRequest;
import com.uti.svcrooms.dto.RoomRequest;
import com.uti.svcrooms.dto.RoomResponse;
import com.uti.svcrooms.service.RoomService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Endpoints REST de habitaciones. Los errores los maneja GlobalExceptionHandler (sin try/catch).
 */
@RestController
@RequestMapping("/api/v1/rooms")
public class RoomController {

    @Autowired
    private RoomService roomService;

    /** GET /api/v1/rooms - Lista todas las habitaciones. */
    @GetMapping
    public ResponseEntity<List<RoomResponse>> findAll() {
        return ResponseEntity.ok(roomService.findAll());
    }

    /** GET /api/v1/rooms/{id} - Obtiene una habitacion por ID. */
    @GetMapping("/{id}")
    public ResponseEntity<RoomResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(roomService.findById(id));
    }

    /** POST /api/v1/rooms - Registra una nueva habitacion (201 Created). */
    @PostMapping
    public ResponseEntity<RoomResponse> create(@Valid @RequestBody RoomRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(roomService.create(request));
    }

    /** GET /api/v1/rooms/{id}/availability - Consulta la disponibilidad. */
    @GetMapping("/{id}/availability")
    public ResponseEntity<AvailabilityResponse> getAvailability(@PathVariable Long id) {
        return ResponseEntity.ok(roomService.getAvailability(id));
    }

    /** PATCH /api/v1/rooms/{id}/availability - Actualiza la disponibilidad. */
    @PatchMapping("/{id}/availability")
    public ResponseEntity<AvailabilityResponse> updateAvailability(@PathVariable Long id,
                                                                   @Valid @RequestBody AvailabilityUpdateRequest request) {
        return ResponseEntity.ok(roomService.updateAvailability(id, request));
    }
}
