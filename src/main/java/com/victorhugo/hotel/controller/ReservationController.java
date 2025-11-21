package com.victorhugo.hotel.controller;

import com.victorhugo.hotel.dto.ReservationRequest;
import com.victorhugo.hotel.dto.ReservationResponse;
import com.victorhugo.hotel.model.Reservation;
import com.victorhugo.hotel.model.Room;
import com.victorhugo.hotel.model.Status;
import com.victorhugo.hotel.service.ReservationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
@Slf4j
public class ReservationController {

    private final ReservationService reservationService;

    @PostMapping
    public ResponseEntity<ReservationResponse> createReservation(@RequestBody ReservationRequest request) {
        log.info("POST /reservations");
        Reservation reservation = reservationService.createReservation(request);
        return ResponseEntity.ok(mapToResponse(reservation));
    }

    @GetMapping
    public ResponseEntity<List<ReservationResponse>> findAll() {
        log.info("GET /reservations");
        List<ReservationResponse> responses = reservationService.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservationResponse> findById(@PathVariable Long id) {
        log.info("GET /reservations/{}", id);
        Reservation reservation = reservationService.findById(id);
        if (reservation == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(mapToResponse(reservation));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestParam Status status) {
        log.info("PUT /reservations/{}/status", id);
        try {
            Reservation updated = reservationService.updateStatus(id, status);
            return ResponseEntity.ok(mapToResponse(updated));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/occupied-rooms")
    public ResponseEntity<List<Room>> getOccupiedRooms() {
        log.info("GET /reservations/occupied-rooms");
        List<Room> occupied = reservationService.getOccupiedRooms();
        return ResponseEntity.ok(occupied);
    }

    @GetMapping("/by-date-range")
    public ResponseEntity<List<ReservationResponse>> getReservationsByDateRange(
            @RequestParam LocalDate start,
            @RequestParam LocalDate end) {
        log.info("GET /reservations/by-date-range");
        List<ReservationResponse> responses = reservationService.findReservationsByDateRange(start, end).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    private ReservationResponse mapToResponse(Reservation reservation) {
        ReservationResponse response = new ReservationResponse();
        BeanUtils.copyProperties(reservation, response);
        if (reservation.getCustomer() != null) {
            response.setCustomerId(reservation.getCustomer().getId());
            response.setCustomerName(reservation.getCustomer().getName());
        }
        if (reservation.getRoom() != null) {
            response.setRoomId(reservation.getRoom().getId());
            response.setRoomNumber(reservation.getRoom().getNumber());
        }
        return response;
    }
}
