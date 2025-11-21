package com.victorhugo.hotel.service;

import com.victorhugo.hotel.dto.CustomerRequest;
import com.victorhugo.hotel.model.Address;
import com.victorhugo.hotel.model.Customer;
import com.victorhugo.hotel.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerService {

    private final CustomerRepository customerRepository;

    public List<Customer> findAll() {
        log.info("Buscando todos os clientes");
        return customerRepository.findAll();
    }

    public Customer findById(Long id) {
        log.info("Buscando cliente com ID {}", id);
        Optional<Customer> customer = customerRepository.findById(id);
        if (customer.isEmpty()) {
            log.warn("Cliente com ID {} não encontrado", id);
            return null;
        }
        return customer.get();
    }

    public Customer createCustomer(CustomerRequest request) {
        log.info("Criando cliente: {}", request.getName());
        Customer customer = new Customer();
        customer.setName(request.getName());
        customer.setEmail(request.getEmail());
        customer.setPhone(request.getPhone());

        if (request.getAddress() != null) {
            Address address = new Address();
            address.setZipCode(request.getAddress().getZipCode());
            address.setStreet(request.getAddress().getStreet());
            address.setAddressDetails(request.getAddress().getAddressDetails());
            address.setNeighborhood(request.getAddress().getNeighborhood());
            address.setState(request.getAddress().getState());

            customer.setAddress(address);
            address.setCustomer(customer); // referência bidirecional
        }

        Customer saved = customerRepository.save(customer);
        log.info("Cliente criado com ID: {}", saved.getId());
        return saved;
    }

    public Customer updateCustomer(Long id, CustomerRequest request) {
        log.info("Atualizando cliente com ID {}", id);
        Customer customer = findById(id);
        if (customer == null) return null;

        customer.setName(request.getName());
        customer.setEmail(request.getEmail());
        customer.setPhone(request.getPhone());

        if (request.getAddress() != null) {
            Address address = customer.getAddress();
            if (address == null) {
                address = new Address();
            }
            address.setZipCode(request.getAddress().getZipCode());
            address.setStreet(request.getAddress().getStreet());
            address.setAddressDetails(request.getAddress().getAddressDetails());
            address.setNeighborhood(request.getAddress().getNeighborhood());
            address.setState(request.getAddress().getState());

            customer.setAddress(address);
            address.setCustomer(customer);
        }

        Customer updated = customerRepository.save(customer);
        log.info("Cliente atualizado com ID {}", updated.getId());
        return updated;
    }

    public void deleteCustomer(Long id) {
        log.info("Removendo cliente com ID {}", id);
        customerRepository.deleteById(id);
    }
}
