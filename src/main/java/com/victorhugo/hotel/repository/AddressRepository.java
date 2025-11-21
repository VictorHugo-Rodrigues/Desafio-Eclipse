package com.victorhugo.hotel.repository;

import com.victorhugo.hotel.model.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address, Long> {
}
