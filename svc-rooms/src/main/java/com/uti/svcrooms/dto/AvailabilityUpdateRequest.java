package com.uti.svcrooms.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de entrada para actualizar la disponibilidad (PATCH /api/v1/rooms/{id}/availability).
 * Ejemplo: { "availableRooms": 2 }
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AvailabilityUpdateRequest {

    @NotNull(message = "Available rooms is required")
    private Integer availableRooms;
}
