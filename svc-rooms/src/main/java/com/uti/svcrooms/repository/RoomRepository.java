package com.uti.svcrooms.repository;

import com.uti.svcrooms.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Acceso a la tabla rooms en rooms-db.
 */
public interface RoomRepository extends JpaRepository<Room, Long> {

    /** Verifica si ya existe una habitacion con ese numero. */
    boolean existsByRoomNumber(String roomNumber);
}
