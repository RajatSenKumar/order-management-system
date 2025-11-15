package com.assignment.ordermanagementsystem.service.service.impl;

import com.assignment.ordermanagementsystem.entity.Customer;
import com.assignment.ordermanagementsystem.exception.ResourceNotFoundException;
import com.assignment.ordermanagementsystem.repository.CustomerRepository;
import com.assignment.ordermanagementsystem.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    @Override
    public Customer addCustomer(Customer customer) {
        try {
            return customerRepository.save(customer);
        } catch (Exception e) {
            throw new RuntimeException("Failed to add customer: " + e.getMessage(), e);
        }
    }

    @Override
    public Customer updateCustomer(Long id, Customer customer) {
        try {
            Customer existing = customerRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Customer not found with ID: " + id));
            existing.setName(customer.getName());
            existing.setEmail(customer.getEmail());
            existing.setPhone(customer.getPhone());
            return customerRepository.save(existing);
        } catch (Exception e) {
            throw new RuntimeException("Failed to update customer: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Customer> getAllCustomers() {
        try {
            return customerRepository.findAll();
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch customers", e);
        }
    }

    @Override
    public Customer getCustomerById(Long id) {
        try {
            return customerRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Customer not found with ID: " + id));
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch customer", e);
        }
    }
}
