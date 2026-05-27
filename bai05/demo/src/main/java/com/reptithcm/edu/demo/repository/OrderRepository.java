package com.reptithcm.edu.demo.repository;

import com.reptithcm.edu.demo.entity.Line;
import com.reptithcm.edu.demo.entity.Order;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class OrderRepository {
    private static final List<Order> orders = new ArrayList<>();
    static {
        orders.add(new Order("order101", "ta tho", "0123123", "line101"));
        orders.add(new Order("order102", "ta tho", "0123123", "line101"));
        orders.add(new Order("order103", "ta tho", "0123123", "line102"));
    }

    private final LineRepository lineRepository;

    public OrderRepository(LineRepository lineRepository) {
        this.lineRepository = lineRepository;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public Optional<Order> getOrderById(String id){
        return orders.stream().filter(o -> o.getId().equals(id)).findAny();
    }

    public Order orderLine(Order request){
        Line line = lineRepository.getLineById(request.getId()).orElseThrow(() -> new RuntimeException("Line not found"));
        line.setAvailableSlot(line.getAvailableSlot() - 1);
        orders.add(new Order(request.getId(), request.getClientName(), request.getClientPhoneNumber(), request.getLineId()));
        return request;
    }

    public Order updateOrder(String id, Order request){
        Order order =getOrderById(id).orElseThrow(() -> new RuntimeException("Order Not found"));
        order.setClientName(request.getClientName());
        order.setClientPhoneNumber(request.getClientPhoneNumber());
        order.setLineId(request.getLineId());
        return order;
    }

    public Boolean deleteOrder(String id){
        return orders.removeIf(o -> o.getId().equals(id));
    }
}
