package com.victorhugo.hotel.dto;

import com.victorhugo.hotel.model.Status;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ReservationResponse {
    private Long id;
    private LocalDate startDate;
    private LocalDate endDate;
    private Status status;

    private Long customerId;
    private String customerName;

    private Long roomId;
    private String roomNumber;
}
