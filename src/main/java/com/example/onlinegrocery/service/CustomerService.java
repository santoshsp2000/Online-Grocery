package com.example.onlinegrocery.service;

import com.example.onlinegrocery.entity.Customer;
import com.example.onlinegrocery.exception.ResourceNotFoundException;
import com.example.onlinegrocery.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository repository;

    public Customer create(Customer customer) {
        return repository.save(customer);
    }

    public Customer getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id " + id));
    }

    public List<Customer> getAll() {
        return repository.findAll();
    }

    public Customer update(Long id, Customer updatedCustomer) {
        Customer customer = getById(id);
        customer.setName(updatedCustomer.getName());
        customer.setEmail(updatedCustomer.getEmail());
        customer.setAddress(updatedCustomer.getAddress());
        customer.setPhone(updatedCustomer.getPhone());
        return repository.save(customer);
    }

    public void delete(Long id) {
        repository.delete(getById(id));
    }
}