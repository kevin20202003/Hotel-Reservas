package com.uti.svcreservations.repository;

import com.uti.svcreservations.model.Reservation;
import com.uti.svcreservations.model.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Acceso a la tabla reservations en reservations-db.
 */
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    /** Reservas de un huesped por su email. */
    List<Reservation> findByGuestEmail(String guestEmail);

    /** Verifica si el huesped ya tiene una reserva con ese estado para la misma habitacion. */
    boolean existsByGuestEmailAndRoomIdAndStatus(String guestEmail, Long roomId, ReservationStatus status);
}
