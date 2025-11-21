package com.victorhugo.hotel.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class ReservationRequest {
    private Long customerId;
    private Long roomId;
    private LocalDate startDate;
    private LocalDate endDate;
}
