package com.assignment.ordermanagementsystem.service;

import com.assignment.ordermanagementsystem.entity.Customer;

import java.util.List;

public interface CustomerService {
    Customer addCustomer(Customer customer);
    Customer updateCustomer(Long id, Customer customer);
    List<Customer> getAllCustomers();
    Customer getCustomerById(Long id);
}
