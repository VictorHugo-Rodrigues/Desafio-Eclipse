package com.victorhugo.hotel.controller;

import com.victorhugo.hotel.dto.AddressDTO;
import com.victorhugo.hotel.dto.CustomerRequest;
import com.victorhugo.hotel.dto.CustomerResponse;
import com.victorhugo.hotel.model.Customer;
import com.victorhugo.hotel.service.CustomerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
@Slf4j
public class CustomerController {

    private final CustomerService customerService;

    @GetMapping
    public List<CustomerResponse> getAllCustomers() {
        log.info("GET /customers");
        return customerService.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @PostMapping
    public ResponseEntity<CustomerResponse> createCustomer(@RequestBody CustomerRequest request) {
        log.info("POST /customers");
        Customer customer = customerService.createCustomer(request);
        return ResponseEntity.ok(mapToResponse(customer));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> getCustomerById(@PathVariable Long id) {
        log.info("GET /customers/{}", id);
        Customer customer = customerService.findById(id);
        if (customer == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(mapToResponse(customer));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustomerResponse> updateCustomer(@PathVariable Long id,
                                                           @RequestBody CustomerRequest request) {
        log.info("PUT /customers/{}", id);
        Customer updated = customerService.updateCustomer(id, request);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(mapToResponse(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
        log.info("DELETE /customers/{}", id);
        customerService.deleteCustomer(id);
        return ResponseEntity.noContent().build();
    }

    private CustomerResponse mapToResponse(Customer customer) {
        CustomerResponse response = new CustomerResponse();
        BeanUtils.copyProperties(customer, response);

        if (customer.getAddress() != null) {
            AddressDTO addressDTO = new AddressDTO();
            BeanUtils.copyProperties(customer.getAddress(), addressDTO);
            response.setAddress(addressDTO);
        }

        return response;
    }
}
