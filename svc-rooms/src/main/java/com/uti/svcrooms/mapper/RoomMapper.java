package com.uti.svcrooms.mapper;

import com.uti.svcrooms.dto.AvailabilityResponse;
import com.uti.svcrooms.dto.RoomRequest;
import com.uti.svcrooms.dto.RoomResponse;
import com.uti.svcrooms.model.Room;
import org.springframework.stereotype.Component;

/**
 * Convierte entre la entidad Room y sus DTOs.
 */
@Component
public class RoomMapper {

    /** Convierte el DTO de entrada en una entidad nueva. */
    public Room toEntity(RoomRequest request) {
        return Room.builder()
                .roomNumber(request.getRoomNumber())
                .type(request.getType())
                .pricePerNight(request.getPricePerNight())
                .totalCapacity(request.getTotalCapacity())
                .availableRooms(request.getAvailableRooms())
                .floor(request.getFloor())
                .description(request.getDescription())
                .build();
    }

    /** Convierte la entidad en el DTO de salida. */
    public RoomResponse toResponse(Room room) {
        return RoomResponse.builder()
                .id(room.getId())
                .roomNumber(room.getRoomNumber())
                .type(room.getType())
                .pricePerNight(room.getPricePerNight())
                .totalCapacity(room.getTotalCapacity())
                .availableRooms(room.getAvailableRooms())
                .floor(room.getFloor())
                .description(room.getDescription())
                .build();
    }

    /** Construye la respuesta de disponibilidad de una habitacion. */
    public AvailabilityResponse toAvailability(Room room) {
        return AvailabilityResponse.builder()
                .roomId(room.getId())
                .available(room.getAvailableRooms() > 0)
                .availableRooms(room.getAvailableRooms())
                .build();
    }
}
