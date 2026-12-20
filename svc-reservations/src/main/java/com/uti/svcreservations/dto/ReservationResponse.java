package com.uti.svcreservations.dto;

import com.uti.svcreservations.model.ReservationStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * DTO de salida "enriquecido": datos de la reserva + datos de la habitacion obtenidos de svc-rooms.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReservationResponse {

    private Long id;

    private Long roomId;

    private String guestName;

    private String guestEmail;

    private LocalDate checkInDate;

    private LocalDate checkOutDate;

    private Integer totalNights;

    private ReservationStatus status;

    private LocalDateTime createdAt;

    // Datos que vienen de svc-rooms
    private String roomNumber;

    private String roomType;

    private Double pricePerNight;
}
