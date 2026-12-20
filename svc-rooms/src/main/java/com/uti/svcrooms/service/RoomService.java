package com.uti.svcrooms.service;

import com.uti.svcrooms.dto.AvailabilityResponse;
import com.uti.svcrooms.dto.AvailabilityUpdateRequest;
import com.uti.svcrooms.dto.RoomRequest;
import com.uti.svcrooms.dto.RoomResponse;

import java.util.List;

/**
 * Contrato de la logica de negocio de habitaciones.
 */
public interface RoomService {

    /** Lista todas las habitaciones. */
    List<RoomResponse> findAll();

    /** Obtiene una habitacion por su ID. */
    RoomResponse findById(Long id);

    /** Registra una nueva habitacion. */
    RoomResponse create(RoomRequest request);

    /** Consulta la disponibilidad de una habitacion. */
    AvailabilityResponse getAvailability(Long id);

    /** Actualiza la cantidad de habitaciones disponibles. */
    AvailabilityResponse updateAvailability(Long id, AvailabilityUpdateRequest request);
}
