package com.victorhugo.hotel.repository;

import com.victorhugo.hotel.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {

    @Query("SELECT DISTINCT r FROM Room r JOIN Reservation res ON r.id = res.room.id WHERE res.status = 'IN_USE'")
    List<Room> findOccupiedRooms();
}