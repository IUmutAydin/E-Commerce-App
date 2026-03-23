package com.founder.ecommerce.controller;

import com.founder.ecommerce.order.OrderRequest;
import com.founder.ecommerce.order.OrderResponse;
import com.founder.ecommerce.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<Integer> createOrder(@RequestBody @Valid OrderRequest request) {
        return ResponseEntity.ok(orderService.createOrder(request));
    }

    @GetMapping
    public ResponseEntity<List<OrderResponse>> getOrders() {
        return ResponseEntity.ok(orderService.getOrders());
    }

    @GetMapping("{orderID}")
    public ResponseEntity<OrderResponse> getOrderByID(@PathVariable Integer orderID) {
        return ResponseEntity.ok(orderService.getOrderByID(orderID));
    }

    @PutMapping
    public ResponseEntity<Void> updateOrder(@RequestBody @Valid OrderRequest request) {
        orderService.updateOrder(request);

        return ResponseEntity.ok().build();
    }

    @DeleteMapping("{orderID}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Integer orderID) {
        orderService.deleteOrder(orderID);

        return ResponseEntity.accepted().build();
    }

}
