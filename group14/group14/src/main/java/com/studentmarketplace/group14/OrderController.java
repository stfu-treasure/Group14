package com.studentmarketplace.group14;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class OrderController {

    @Autowired
    OrderService service;

    // GET all orders
    @GetMapping("/Order")
    public List<Order> viewOrders() {
        return service.viewOrders();
    }

    // GET order by ID
    @GetMapping("/Order/{id}")
    public Optional<Order> findOrder(@PathVariable int id) {
        return service.findOrder(id);
    }

    // POST: Add order
    @PostMapping("/Order")
    public Order addOrder(@RequestBody Order order) {
        return service.addOrder(order);
    }

    // PUT: Update order
    @PutMapping("/Order/{id}")
    public Order updateOrder(@PathVariable int id,
                             @RequestBody Order order) {
        return service.updateOrder(id, order);
    }

    // DELETE: Delete order
    @DeleteMapping("/Order/{id}")
    public String deleteOrder(@PathVariable int id) {
        service.deleteOrder(id);
        return "Order deleted successfully";
    }
}
