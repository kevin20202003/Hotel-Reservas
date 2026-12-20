package com.uti.svcreservations.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * DTO de entrada para crear una reserva (POST /api/v1/reservations).
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReservationRequest {

    @NotNull(message = "Room id is required")
    @Min(value = 1, message = "Room id must be greater than zero")
    private Long roomId;

    @NotBlank(message = "Guest name is required")
    @Size(max = 150, message = "Guest name cannot exceed 150 characters")
    private String guestName;

    @NotBlank(message = "Guest email is required")
    @Email(message = "Guest email must be valid")
    private String guestEmail;

    @NotNull(message = "Check-in date is required (yyyy-MM-dd)")
    private LocalDate checkInDate;

    @NotNull(message = "Check-out date is required (yyyy-MM-dd)")
    private LocalDate checkOutDate;
}
