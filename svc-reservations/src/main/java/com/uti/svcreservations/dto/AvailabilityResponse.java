package com.uti.svcreservations.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO con la disponibilidad que devuelve svc-rooms (GET /api/v1/rooms/{id}/availability).
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AvailabilityResponse {

    private Long roomId;

    private Boolean available;

    private Integer availableRooms;
}
