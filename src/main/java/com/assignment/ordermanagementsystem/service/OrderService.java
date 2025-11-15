package com.assignment.ordermanagementsystem.service;

import com.assignment.ordermanagementsystem.dto.OrderRequest;
import com.assignment.ordermanagementsystem.entity.Customer;
import com.assignment.ordermanagementsystem.entity.Order;

import java.util.List;
import java.util.Map;

public interface OrderService {
    Order placeOrder(OrderRequest orderRequest);
    List<Order> getOrdersByCustomerId(Long customerId);
    Map<String, Long> getTotalOrdersPerCustomer();
    List<Customer> getTop5Customers();
}