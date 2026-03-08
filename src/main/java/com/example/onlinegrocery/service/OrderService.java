package com.example.onlinegrocery.service;

import com.example.onlinegrocery.entity.Customer;
import com.example.onlinegrocery.entity.GroceryItem;
import com.example.onlinegrocery.entity.Order;
import com.example.onlinegrocery.exception.ResourceNotFoundException;
import com.example.onlinegrocery.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository repository;
    private final CustomerService customerService;
    private final GroceryItemService itemService;

    public Order create(Long customerId, List<Long> itemIds) {
        Customer customer = customerService.getById(customerId);
        List<GroceryItem> items = itemIds.stream()
                .map(itemService::getById)
                .toList();

        double totalPrice = items.stream()
                .mapToDouble(GroceryItem::getPrice)
                .sum();

        Order order = Order.builder()
                .customer(customer)
                .items(items)
                .orderDate(LocalDate.now())
                .totalPrice(totalPrice)
                .build();

        return repository.save(order);
    }

    public Order getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id " + id));
    }

    public List<Order> getAll() {
        return repository.findAll();
    }

    public void delete(Long id) {
        repository.delete(getById(id));
    }
}