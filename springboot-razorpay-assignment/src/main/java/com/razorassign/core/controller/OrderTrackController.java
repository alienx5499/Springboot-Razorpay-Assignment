package com.razorassign.core.controller;

import com.razorassign.core.dto.OrderCreateInput;
import com.razorassign.core.dto.OrderView;
import com.razorassign.core.service.OrderAssemblyService;
import com.razorassign.core.service.OrderReadService;
import jakarta.validation.Valid;
import java.net.URI;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class OrderTrackController {

    private final OrderAssemblyService orderAssemblyService;
    private final OrderReadService orderReadService;

    public OrderTrackController(OrderAssemblyService orderAssemblyService, OrderReadService orderReadService) {
        this.orderAssemblyService = orderAssemblyService;
        this.orderReadService = orderReadService;
    }

    @PostMapping
    public ResponseEntity<OrderView> createOrder(@Valid @RequestBody OrderCreateInput input) {
        OrderView created = orderAssemblyService.createOrderFromCart(input.getUserId());
        return ResponseEntity.created(URI.create("/api/orders/" + created.getId())).body(created);
    }

    @GetMapping("/{orderId}")
    public OrderView getOrder(@PathVariable String orderId) {
        return orderReadService.getOrder(orderId);
    }
}
