package com.founder.ecommerce.service;

import com.founder.ecommerce.order.OrderLineRequest;
import com.founder.ecommerce.order.OrderLineResponse;
import com.founder.ecommerce.order.OrderMapper;
import com.founder.ecommerce.repository.OrderLineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderLineService {

    private final OrderLineRepository orderLineRepository;

    private final OrderMapper orderMapper;

    public Integer createOrderLine(OrderLineRequest orderLineRequest) {
        var orderLine = orderLineRepository.save(orderMapper.toOrderLine(orderLineRequest));

        return orderLine.getId();
    }

    public List<OrderLineResponse> getOrderLinesByID(Integer orderID) {
        return orderLineRepository
                .findAllByOrderId(orderID)
                .stream()
                .map(orderMapper::toOrderLineResponse)
                .toList();
    }
}
