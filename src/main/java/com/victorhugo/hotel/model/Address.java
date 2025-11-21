package com.victorhugo.hotel.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String zipCode;
    private String street;
    private String addressDetails;
    private String neighborhood;
    private String state;

    @OneToOne(mappedBy = "address")
    @JsonBackReference
    private Customer customer;
}
