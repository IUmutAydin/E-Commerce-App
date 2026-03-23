package com.founder.ecommerce.controller;

import com.founder.ecommerce.order.OrderLineResponse;
import com.founder.ecommerce.order.OrderMapper;
import com.founder.ecommerce.service.OrderLineService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/order-lines")
public class OrderLineController {

    private final OrderLineService orderLineService;

    @GetMapping("order/{orderID}")
    public ResponseEntity<List<OrderLineResponse>> getOrderLines(@PathVariable Integer orderID) {
        return ResponseEntity.ok(orderLineService.getOrderLinesByID(orderID));
    }
}
