package com.namrata.order_service.service;

import com.namrata.order_service.exception.OrderNotFoundException;
import com.namrata.order_service.model.Order;
import com.namrata.order_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository repository;

    public List<Order> getAll() {
        // return all orders from repository
        return repository.findAll();
    }

    public Order getById(Long id) {
        // find by id, throw OrderNotFoundException if not found
        return repository.findById(id).orElseThrow(() -> new OrderNotFoundException("Order not found with id: " + id));
    }

    public Order create(Order order) {
        // save order to repository and return it
        return repository.save(order);
    }

    public Order update(Long id, Order updatedOrder) {
        // find existing order by id, throw OrderNotFoundException if not found
        Order existing = getById(id);
        existing.setCustomerId(updatedOrder.getCustomerId());
        existing.setProductId(updatedOrder.getProductId());
        existing.setQuantity(updatedOrder.getQuantity());
        existing.setStatus(updatedOrder.getStatus());
        return repository.save(existing);
    }

    public void delete(Long id) {
        // check order exists first, then delete by id
        if (!repository.existsById(id)) {
            throw new OrderNotFoundException("Order not found with id: " + id);
        }
        repository.deleteById(id);
    }
}