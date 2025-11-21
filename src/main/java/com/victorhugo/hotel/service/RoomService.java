package com.victorhugo.hotel.service;

import com.victorhugo.hotel.dto.RoomRequest;
import com.victorhugo.hotel.model.Room;
import com.victorhugo.hotel.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class RoomService {

    private final RoomRepository roomRepository;

    public List<Room> findAll() {
        log.info("Buscando todos os quartos");
        return roomRepository.findAll();
    }

    public Room findById(Long id) {
        log.info("Buscando quarto com ID {}", id);
        Optional<Room> room = roomRepository.findById(id);
        if (room.isEmpty()) {
            log.warn("Quarto com ID {} não encontrado", id);
            return null;
        }
        return room.get();
    }

    public Room createRoom(RoomRequest request) {
        log.info("Criando quarto: {}", request.getNumber());
        Room room = new Room();
        room.setNumber(request.getNumber());
        room.setPrice(request.getPrice());
        room.setAvailable(request.getAvailable() != null ? request.getAvailable() : true);
        Room saved = roomRepository.save(room);
        log.info("Quarto criado com ID {}", saved.getId());
        return saved;
    }

    public Room updateRoom(Long id, RoomRequest request) {
        log.info("Atualizando quarto com ID {}", id);
        Room room = findById(id);
        if (room == null) return null;
        room.setNumber(request.getNumber());
        room.setPrice(request.getPrice());
        room.setAvailable(request.getAvailable() != null ? request.getAvailable() : true);
        Room updated = roomRepository.save(room);
        log.info("Quarto atualizado com ID {}", updated.getId());
        return updated;
    }

    public void deleteRoom(Long id) {
        log.info("Removendo quarto com ID {}", id);
        roomRepository.deleteById(id);
    }
}
