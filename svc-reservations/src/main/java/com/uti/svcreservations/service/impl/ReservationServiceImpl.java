package com.uti.svcreservations.service.impl;

import com.uti.svcreservations.client.RoomsRestTemplateClient;
import com.uti.svcreservations.client.RoomsWebClient;
import com.uti.svcreservations.dto.AvailabilityResponse;
import com.uti.svcreservations.dto.ReservationRequest;
import com.uti.svcreservations.dto.ReservationResponse;
import com.uti.svcreservations.dto.RoomResponse;
import com.uti.svcreservations.exception.BadRequestException;
import com.uti.svcreservations.exception.BussinessRuleException;
import com.uti.svcreservations.exception.ResourceNotFoundException;
import com.uti.svcreservations.mapper.ReservationMapper;
import com.uti.svcreservations.model.Reservation;
import com.uti.svcreservations.model.ReservationStatus;
import com.uti.svcreservations.repository.ReservationRepository;
import com.uti.svcreservations.service.ReservationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;
import java.util.List;

/**
 * Implementacion de la logica de negocio de reservas.
 *
 * Uso de clientes HTTP segun la especificacion:
 * - createReservation():      RestTemplate (disponibilidad) + WebClient (datos del cuarto)
 * - getReservationById():     RestTemplate
 * - getReservationsByEmail(): WebClient
 * - checkout():               RestTemplate
 */
@Slf4j
@Service
public class ReservationServiceImpl implements ReservationService {

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private ReservationMapper reservationMapper;

    @Autowired
    private RoomsRestTemplateClient roomsRestTemplateClient;

    @Autowired
    private RoomsWebClient roomsWebClient;

    /**
     * Crea una reserva.
     * 1. checkOutDate debe ser posterior a checkInDate (400).
     * 2. Verifica la disponibilidad en svc-rooms con RestTemplate (422 si no hay).
     * 3. El huesped no puede tener otra reserva ACTIVE para la misma habitacion (422).
     * 4. Calcula totalNights, guarda y enriquece la respuesta con WebClient.
     */
    @Override
    public ReservationResponse createReservation(ReservationRequest request) {
        log.info("Creating reservation for {} in room {}", request.getGuestEmail(), request.getRoomId());

        if (!request.getCheckOutDate().isAfter(request.getCheckInDate())) {
            throw new BadRequestException("Check-out date must be after check-in date");
        }

        AvailabilityResponse availability = roomsRestTemplateClient.checkAvailability(request.getRoomId());
        if (availability == null || !Boolean.TRUE.equals(availability.getAvailable())) {
            throw new BussinessRuleException("Room is not available");
        }

        if (reservationRepository.existsByGuestEmailAndRoomIdAndStatus(
                request.getGuestEmail(), request.getRoomId(), ReservationStatus.ACTIVE)) {
            throw new BussinessRuleException("Guest already has an ACTIVE reservation for this room");
        }

        Reservation reservation = reservationMapper.toEntity(request);
        reservation.setStatus(ReservationStatus.ACTIVE);
        reservation.setTotalNights((int) ChronoUnit.DAYS.between(request.getCheckInDate(), request.getCheckOutDate()));
        Reservation saved = reservationRepository.save(reservation);
        log.info("Reservation {} created ({} nights)", saved.getId(), saved.getTotalNights());

        RoomResponse room = roomsWebClient.getRoomById(saved.getRoomId());
        return reservationMapper.toResponse(saved, room);
    }

    /** Obtiene una reserva por ID y la enriquece con RestTemplate. */
    @Override
    public ReservationResponse getReservationById(Long id) {
        log.info("Getting reservation {}", id);
        Reservation reservation = getReservationOrThrow(id);
        RoomResponse room = roomsRestTemplateClient.getRoomById(reservation.getRoomId());
        return reservationMapper.toResponse(reservation, room);
    }

    /** Obtiene las reservas de un huesped y enriquece cada una con WebClient. */
    @Override
    public List<ReservationResponse> getReservationsByEmail(String email) {
        log.info("Getting reservations of guest {}", email);
        return reservationRepository.findByGuestEmail(email).stream()
                .map(reservation -> reservationMapper.toResponse(
                        reservation, roomsWebClient.getRoomById(reservation.getRoomId())))
                .toList();
    }

    /** Registra el checkout: solo se permite si la reserva esta ACTIVE (422). Usa RestTemplate. */
    @Override
    public ReservationResponse checkout(Long id) {
        log.info("Checking out reservation {}", id);
        Reservation reservation = getReservationOrThrow(id);
        if (reservation.getStatus() != ReservationStatus.ACTIVE) {
            throw new BussinessRuleException(
                    "Only ACTIVE reservations can be checked out. Current status: " + reservation.getStatus());
        }

        reservation.setStatus(ReservationStatus.COMPLETED);
        Reservation saved = reservationRepository.save(reservation);
        log.info("Reservation {} checked out", id);

        RoomResponse room = roomsRestTemplateClient.getRoomById(saved.getRoomId());
        return reservationMapper.toResponse(saved, room);
    }

    /** Obtiene la entidad o lanza ResourceNotFoundException (404). */
    private Reservation getReservationOrThrow(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation not found with id: " + id));
    }
}
