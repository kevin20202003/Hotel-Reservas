package com.uti.svcreservations.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Entidad JPA que representa una reserva (tabla reservations).
 * roomId es solo una referencia al ID de svc-rooms: no hay Foreign Key porque
 * cada microservicio tiene su propia base de datos.
 */
@Data
@Entity
@Table(name = "reservations")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "room_id", nullable = false)
    private Long roomId;

    @Column(name = "guest_name", nullable = false, length = 150)
    private String guestName;

    @Column(name = "guest_email", nullable = false, length = 150)
    private String guestEmail;

    @Column(name = "check_in_date", nullable = false)
    private LocalDate checkInDate;

    @Column(name = "check_out_date", nullable = false)
    private LocalDate checkOutDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ReservationStatus status;

    @Column(name = "total_nights")
    private Integer totalNights;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    /** Asigna la fecha de creacion automaticamente antes de guardar. */
    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }
}
