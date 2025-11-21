package com.victorhugo.hotel.dto;

import lombok.Data;

@Data
public class AddressDTO {
    private String zipCode;
    private String street;
    private String addressDetails;
    private String neighborhood;
    private String state;
}
