package org.example;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class MemoryOrderRepository implements OrderRepository {
    private final Map<String, Order> base = new HashMap<>();

    @Override
    public Optional<Order> findById(Integer id) {
        return Optional.empty();
    }

    @Override
    public void save(Order order) {

    }

    @Override
    public Optional<Order> findById(String id) {
        return Optional.ofNullable(base.get(id));
    }
}
