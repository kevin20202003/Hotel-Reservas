package com.uti.svcrooms.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de salida para consultar la disponibilidad de una habitacion.
 * Formato: { "roomId": 1, "available": true, "availableRooms": 3 }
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
