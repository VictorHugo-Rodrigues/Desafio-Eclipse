package com.victorhugo.hotel.repository;

import com.victorhugo.hotel.model.Reservation;
import com.victorhugo.hotel.model.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    boolean existsByRoomIdAndStatus(Long roomId, Status status);

    @Transactional
    @Modifying
    @Query("UPDATE Reservation r SET r.status = :status WHERE r.id = :id")
    int updateStatusOnly(Long id, Status status);

    List<Reservation> findByStartDateBetween(LocalDate start, LocalDate end);

    List<Reservation> findByStatus(Status status);
}
