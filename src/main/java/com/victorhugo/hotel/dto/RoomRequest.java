package com.victorhugo.hotel.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class RoomRequest {
    @NotBlank
    private String number;

    @Positive
    private Double price;

    private Boolean available = true;
}
