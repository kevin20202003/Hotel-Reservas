package com.uti.svcrooms.service.impl;

import com.uti.svcrooms.dto.AvailabilityResponse;
import com.uti.svcrooms.dto.AvailabilityUpdateRequest;
import com.uti.svcrooms.dto.RoomRequest;
import com.uti.svcrooms.dto.RoomResponse;
import com.uti.svcrooms.exception.BussinessRuleException;
import com.uti.svcrooms.exception.DuplicateResourceException;
import com.uti.svcrooms.exception.ResourceNotFoundException;
import com.uti.svcrooms.mapper.RoomMapper;
import com.uti.svcrooms.model.Room;
import com.uti.svcrooms.repository.RoomRepository;
import com.uti.svcrooms.service.RoomService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementacion de la logica de negocio de habitaciones.
 */
@Slf4j
@Service
public class RoomServiceImpl implements RoomService {

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private RoomMapper roomMapper;

    /** Lista todas las habitaciones registradas. */
    @Override
    public List<RoomResponse> findAll() {
        log.info("Listing all rooms");
        return roomRepository.findAll().stream()
                .map(roomMapper::toResponse)
                .toList();
    }

    /** Busca una habitacion por ID o lanza 404 si no existe. */
    @Override
    public RoomResponse findById(Long id) {
        log.info("Finding room with id {}", id);
        return roomMapper.toResponse(getRoomOrThrow(id));
    }

    /**
     * Registra una habitacion.
     * Reglas: roomNumber unico (409) y 0 <= availableRooms <= totalCapacity (422).
     */
    @Override
    public RoomResponse create(RoomRequest request) {
        log.info("Creating room {}", request.getRoomNumber());
        if (roomRepository.existsByRoomNumber(request.getRoomNumber())) {
            throw new DuplicateResourceException("Room number " + request.getRoomNumber() + " already exists");
        }
        validateAvailableRooms(request.getAvailableRooms(), request.getTotalCapacity());

        Room saved = roomRepository.save(roomMapper.toEntity(request));
        log.info("Room {} created with id {}", saved.getRoomNumber(), saved.getId());
        return roomMapper.toResponse(saved);
    }

    /** Devuelve la disponibilidad de una habitacion: available = availableRooms > 0. */
    @Override
    public AvailabilityResponse getAvailability(Long id) {
        log.info("Checking availability of room {}", id);
        return roomMapper.toAvailability(getRoomOrThrow(id));
    }

    /** Actualiza availableRooms respetando las reglas de negocio (422). */
    @Override
    public AvailabilityResponse updateAvailability(Long id, AvailabilityUpdateRequest request) {
        log.info("Updating availability of room {} to {}", id, request.getAvailableRooms());
        Room room = getRoomOrThrow(id);
        validateAvailableRooms(request.getAvailableRooms(), room.getTotalCapacity());

        room.setAvailableRooms(request.getAvailableRooms());
        return roomMapper.toAvailability(roomRepository.save(room));
    }

    /** Obtiene la entidad o lanza ResourceNotFoundException (404). */
    private Room getRoomOrThrow(Long id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with id: " + id));
    }

    /** Valida que availableRooms no sea negativo ni supere totalCapacity (422). */
    private void validateAvailableRooms(Integer availableRooms, Integer totalCapacity) {
        if (availableRooms < 0) {
            throw new BussinessRuleException("Available rooms cannot be negative");
        }
        if (availableRooms > totalCapacity) {
            throw new BussinessRuleException("Available rooms cannot exceed total capacity (" + totalCapacity + ")");
        }
    }
}
