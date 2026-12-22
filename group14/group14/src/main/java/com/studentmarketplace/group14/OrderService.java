package com.studentmarketplace.group14;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    OrderRepo repo;

    // GET all orders
    public List<Order> viewOrders() {
        return repo.findAll();
    }

    // GET order by ID
    public Optional<Order> findOrder(int id) {
        return repo.findById(id);
    }

    // POST: Add order
    public Order addOrder(Order order) {
        return repo.save(order);
    }

    // PUT: Update order
    public Order updateOrder(int id, Order order) {

        Order existingOrder = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        existingOrder.setOrderDate(order.getOrderDate());
        existingOrder.setTotalAmount(order.getTotalAmount());
        existingOrder.setCustomer(order.getCustomer());

        return repo.save(existingOrder);
    }

    // DELETE: Delete order
    public void deleteOrder(int id) {
        repo.deleteById(id);
    }
}
