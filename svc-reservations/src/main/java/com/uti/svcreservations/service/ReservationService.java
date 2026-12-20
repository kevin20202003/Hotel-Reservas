package com.uti.svcreservations.service;

import com.uti.svcreservations.dto.ReservationRequest;
import com.uti.svcreservations.dto.ReservationResponse;

import java.util.List;

/**
 * Contrato de la logica de negocio de reservas.
 */
public interface ReservationService {

    /** Crea una reserva verificando la disponibilidad en svc-rooms. */
    ReservationResponse createReservation(ReservationRequest request);

    /** Obtiene una reserva por ID con los datos de la habitacion. */
    ReservationResponse getReservationById(Long id);

    /** Obtiene las reservas de un huesped por su email. */
    List<ReservationResponse> getReservationsByEmail(String email);

    /** Registra la salida del huesped (solo reservas ACTIVE). */
    ReservationResponse checkout(Long id);
}
