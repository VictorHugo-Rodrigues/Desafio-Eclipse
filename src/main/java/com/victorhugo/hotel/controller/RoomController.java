package com.victorhugo.hotel.controller;

import com.victorhugo.hotel.dto.RoomRequest;
import com.victorhugo.hotel.dto.RoomResponse;
import com.victorhugo.hotel.model.Room;
import com.victorhugo.hotel.service.RoomService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/rooms")
@RequiredArgsConstructor
@Slf4j
public class RoomController {

    private final RoomService roomService;

    @GetMapping
    public List<RoomResponse> getAllRooms() {
        log.info("GET /rooms");
        return roomService.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @PostMapping
    public ResponseEntity<RoomResponse> createRoom(@RequestBody RoomRequest request) {
        log.info("POST /rooms");
        Room room = roomService.createRoom(request);
        return ResponseEntity.ok(mapToResponse(room));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RoomResponse> getRoomById(@PathVariable Long id) {
        log.info("GET /rooms/{}", id);
        Room room = roomService.findById(id);
        if (room == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(mapToResponse(room));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RoomResponse> updateRoom(@PathVariable Long id, @RequestBody RoomRequest request) {
        log.info("PUT /rooms/{}", id);
        Room updated = roomService.updateRoom(id, request);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(mapToResponse(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRoom(@PathVariable Long id) {
        log.info("DELETE /rooms/{}", id);
        roomService.deleteRoom(id);
        return ResponseEntity.noContent().build();
    }

    private RoomResponse mapToResponse(Room room) {
        RoomResponse response = new RoomResponse();
        BeanUtils.copyProperties(room, response);
        return response;
    }
}
