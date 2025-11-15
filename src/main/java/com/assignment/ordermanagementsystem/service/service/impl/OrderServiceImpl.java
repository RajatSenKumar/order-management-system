package com.assignment.ordermanagementsystem.service.service.impl;

import com.assignment.ordermanagementsystem.dto.OrderRequest;
import com.assignment.ordermanagementsystem.entity.Customer;
import com.assignment.ordermanagementsystem.entity.Order;
import com.assignment.ordermanagementsystem.entity.OrderItem;
import com.assignment.ordermanagementsystem.entity.Product;
import com.assignment.ordermanagementsystem.exception.OutOfStockException;
import com.assignment.ordermanagementsystem.exception.ResourceNotFoundException;
import com.assignment.ordermanagementsystem.repository.CustomerRepository;
import com.assignment.ordermanagementsystem.repository.OrderItemRepository;
import com.assignment.ordermanagementsystem.repository.OrderRepository;
import com.assignment.ordermanagementsystem.repository.ProductRepository;
import com.assignment.ordermanagementsystem.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final OrderItemRepository orderItemRepository;

    @Override
    public Order placeOrder(OrderRequest request) {
        try {
            Customer customer = customerRepository.findById(request.getCustomerId())
                    .orElseThrow(() -> new ResourceNotFoundException("Customer not found with ID: " + request.getCustomerId()));

            Order order = new Order();
            order.setCustomer(customer);
            List<OrderItem> items = new ArrayList<>();
            BigDecimal totalAmount = BigDecimal.ZERO;

            for (OrderRequest.ProductOrder po : request.getProducts()) {
                Product product = productRepository.findById(po.getProductId())
                        .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + po.getProductId()));

                if (product.getStock() < po.getQuantity()) {
                    throw new OutOfStockException("Insufficient stock for: " + product.getName());
                }

                product.setStock(product.getStock() - po.getQuantity());
                productRepository.save(product);

                OrderItem item = new OrderItem();
                item.setOrder(order);
                item.setProduct(product);
                item.setQuantity(po.getQuantity());
                items.add(item);

                totalAmount = totalAmount.add(product.getPrice().multiply(BigDecimal.valueOf(po.getQuantity())));
            }

            order.setItems(items);
            order.setTotalAmount(totalAmount);
            orderRepository.save(order);
            orderItemRepository.saveAll(items);

            return order;

        } catch (ResourceNotFoundException | OutOfStockException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Failed to place order", e);
        }
    }

    @Override
    public List<Order> getOrdersByCustomerId(Long customerId) {
        try {
            return orderRepository.findByCustomerId(customerId);
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch orders", e);
        }
    }

    @Override
    public Map<String, Long> getTotalOrdersPerCustomer() {
        try {
            return orderRepository.findAll().stream()
                    .collect(Collectors.groupingBy(o -> o.getCustomer().getName(), Collectors.counting()));
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch reporting data", e);
        }
    }

    @Override
    public List<Customer> getTop5Customers() {
        try {
            Map<Long, Long> countMap = orderRepository.findAll().stream()
                    .collect(Collectors.groupingBy(o -> o.getCustomer().getId(), Collectors.counting()));

            return countMap.entrySet().stream()
                    .sorted(Map.Entry.<Long, Long>comparingByValue().reversed())
                    .limit(5)
                    .map(e -> customerRepository.findById(e.getKey()).orElse(null))
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch top 5 customers", e);
        }
    }
}
