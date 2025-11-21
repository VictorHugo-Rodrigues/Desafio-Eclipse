package com.victorhugo.hotel.repository;

import com.victorhugo.hotel.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
