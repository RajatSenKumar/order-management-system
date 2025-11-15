package com.assignment.ordermanagementsystem.controller;

import com.assignment.ordermanagementsystem.dto.OrderRequest;
import com.assignment.ordermanagementsystem.entity.Customer;
import com.assignment.ordermanagementsystem.entity.Order;
import com.assignment.ordermanagementsystem.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public Order placeOrder(@RequestBody OrderRequest request) {
        return orderService.placeOrder(request);
    }

    @GetMapping("/customer/{id}")
    public List<Order> getByCustomer(@PathVariable Long id)  {
        return orderService.getOrdersByCustomerId(id);
    }

    @GetMapping("/report/total")
    public Map<String, Long> getTotalOrders() {
        return orderService.getTotalOrdersPerCustomer();
    }

    @GetMapping("/report/top5")
    public List<Customer> getTop5() {
        return orderService.getTop5Customers();
    }
}
