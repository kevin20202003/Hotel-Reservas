package com.uti.svcreservations.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO con los datos de la habitacion que devuelve svc-rooms (GET /api/v1/rooms/{id}).
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoomResponse {

    private Long id;

    private String roomNumber;

    private String type;

    private Double pricePerNight;

    private Integer totalCapacity;

    private Integer availableRooms;

    private Integer floor;

    private String description;
}
