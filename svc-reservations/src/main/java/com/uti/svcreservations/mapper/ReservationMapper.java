package com.uti.svcreservations.mapper;

import com.uti.svcreservations.dto.ReservationRequest;
import com.uti.svcreservations.dto.ReservationResponse;
import com.uti.svcreservations.dto.RoomResponse;
import com.uti.svcreservations.model.Reservation;
import org.springframework.stereotype.Component;

/**
 * Convierte entre la entidad Reservation y sus DTOs.
 */
@Component
public class ReservationMapper {

    /** Convierte el DTO de entrada en una entidad nueva (sin status ni totalNights). */
    public Reservation toEntity(ReservationRequest request) {
        return Reservation.builder()
                .roomId(request.getRoomId())
                .guestName(request.getGuestName())
                .guestEmail(request.getGuestEmail())
                .checkInDate(request.getCheckInDate())
                .checkOutDate(request.getCheckOutDate())
                .build();
    }

    /** Construye la respuesta enriquecida: reserva + datos de la habitacion de svc-rooms. */
    public ReservationResponse toResponse(Reservation reservation, RoomResponse room) {
        return ReservationResponse.builder()
                .id(reservation.getId())
                .roomId(reservation.getRoomId())
                .guestName(reservation.getGuestName())
                .guestEmail(reservation.getGuestEmail())
                .checkInDate(reservation.getCheckInDate())
                .checkOutDate(reservation.getCheckOutDate())
                .totalNights(reservation.getTotalNights())
                .status(reservation.getStatus())
                .createdAt(reservation.getCreatedAt())
                .roomNumber(room != null ? room.getRoomNumber() : null)
                .roomType(room != null ? room.getType() : null)
                .pricePerNight(room != null ? room.getPricePerNight() : null)
                .build();
    }
}
