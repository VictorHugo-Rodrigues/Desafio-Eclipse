package com.victorhugo.hotel.service;

import com.victorhugo.hotel.dto.ReservationRequest;
import com.victorhugo.hotel.model.Customer;
import com.victorhugo.hotel.model.Reservation;
import com.victorhugo.hotel.model.Room;
import com.victorhugo.hotel.model.Status;
import com.victorhugo.hotel.repository.CustomerRepository;
import com.victorhugo.hotel.repository.ReservationRepository;
import com.victorhugo.hotel.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final CustomerRepository customerRepository;
    private final RoomRepository roomRepository;

    public List<Reservation> findAll() {
        log.info("Buscando todas as reservas");
        return reservationRepository.findAll();
    }

    public Reservation findById(Long id) {
        log.info("Buscando reserva com ID {}", id);
        return reservationRepository.findById(id).orElse(null);
    }

    public Reservation createReservation(ReservationRequest request) {
        log.info("Criando reserva para cliente {} e quarto {}", request.getCustomerId(), request.getRoomId());

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        Room room = roomRepository.findById(request.getRoomId())
                .orElseThrow(() -> new RuntimeException("Quarto não encontrado"));

        boolean roomReserved = reservationRepository.existsByRoomIdAndStatus(room.getId(), Status.SCHEDULED);
        if (roomReserved) {
            throw new RuntimeException("Quarto já reservado");
        }

        Reservation reservation = new Reservation();
        reservation.setCustomer(customer);
        reservation.setRoom(room);
        reservation.setStartDate(request.getStartDate());
        reservation.setEndDate(request.getEndDate());
        reservation.setStatus(Status.SCHEDULED);

        return reservationRepository.save(reservation);
    }

    public Reservation updateStatus(Long id, Status status) {
        log.info("Atualizando status da reserva {} para {}", id, status);
        Reservation reservation = findById(id);
        if (reservation == null) throw new RuntimeException("Reserva não encontrada");

        // Não permitir atualizar status finais
        if (reservation.getStatus() == Status.FINISHED ||
                reservation.getStatus() == Status.CANCELED ||
                reservation.getStatus() == Status.ABSENCE) {
            throw new RuntimeException("Não é possível alterar o status de uma reserva finalizada ou cancelada");
        }

        reservation.setStatus(status);
        return reservationRepository.save(reservation);
    }

    public List<Room> getOccupiedRooms() {
        log.info("Buscando quartos ocupados");
        return reservationRepository.findByStatus(Status.IN_USE).stream()
                .map(Reservation::getRoom)
                .collect(Collectors.toList());
    }

    public List<Reservation> findReservationsByDateRange(LocalDate start, LocalDate end) {
        log.info("Buscando reservas entre {} e {}", start, end);
        return reservationRepository.findByStartDateBetween(start, end);
    }
}
