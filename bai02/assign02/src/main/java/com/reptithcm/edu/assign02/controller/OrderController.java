package com.reptithcm.edu.assign02.controller;

import com.reptithcm.edu.assign02.dto.request.OrderRequest;
import com.reptithcm.edu.assign02.model.Order;
import com.reptithcm.edu.assign02.repository.OrderRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
@RequestMapping("/api/v1")
@AllArgsConstructor
@RestController
public class OrderController {
    private final OrderRepository orderRepository;
    @PostMapping("/orders")
    public Order createOrder(@RequestBody OrderRequest request){
        Order order = new Order();
        order.setAddress(request.getAddress());
        order.setQuantity(request.getQuantity());
        order.setProductId(request.getProductId());
        order.setCustomerName(request.getCustomerName());
        return orderRepository.save(order);
    }
}
