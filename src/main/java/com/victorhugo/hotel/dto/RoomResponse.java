package com.victorhugo.hotel.dto;

import lombok.Data;

@Data
public class RoomResponse {
    private Long id;
    private String number;
    private Double price;
    private Boolean available;
}
