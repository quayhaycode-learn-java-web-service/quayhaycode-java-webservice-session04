package com.reptithcm.edu.demo.controller;

import com.reptithcm.edu.demo.entity.Line;
import com.reptithcm.edu.demo.entity.Order;
import com.reptithcm.edu.demo.repository.LineRepository;
import com.reptithcm.edu.demo.repository.OrderRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RestController
@RequestMapping("/api/v1")
@AllArgsConstructor
public class OrderController {
    private final OrderRepository orderRepository;
    private final LineRepository lineRepository;
    @GetMapping("/orders")
    private List<Order> getOrder(){
        return orderRepository.getOrders();
    }

    @GetMapping("/orders/{id}")
    private Order getOrderById(String id, @RequestBody Order request){
        return orderRepository.updateOrder(id, request);
    }

    @PostMapping("/orders")
    private Order createOrder(@RequestBody Order order){
        return orderRepository.orderLine(order);
    }

    @PutMapping("/orders/{id}")
    private Order updateOrder(@PathVariable String id, @RequestBody Order request){
        return orderRepository.updateOrder(id, request);
    }

    @DeleteMapping("/orders/{id}")
    private boolean deleteOrder(@PathVariable String id){
        return orderRepository.deleteOrder(id);
    }

    @GetMapping("/lines")
    private List<Line> getLines(){
        return lineRepository.getLines();
    }

    @GetMapping("/lines/{id}")
    private Line getLine(@PathVariable String id){
        return lineRepository.getLineById(id).orElseThrow(() -> new RuntimeException("Line not found"));
    }

}
