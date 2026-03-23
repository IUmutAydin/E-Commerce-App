package com.founder.ecommerce.service;

import com.founder.ecommerce.customer.CustomerClient;
import com.founder.ecommerce.exception.BusinessException;
import com.founder.ecommerce.kafka.OrderProducer;
import com.founder.ecommerce.order.Order;
import com.founder.ecommerce.order.OrderMapper;
import com.founder.ecommerce.order.OrderRequest;
import com.founder.ecommerce.order.OrderResponse;
import com.founder.ecommerce.payment.PaymentClient;
import com.founder.ecommerce.product.ProductClient;
import com.founder.ecommerce.repository.OrderRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    private final CustomerClient customerClient;

    private final ProductClient productClient;

    private final OrderMapper orderMapper;

    private final OrderLineService orderLineService;

    private final OrderProducer orderProducer;

    private final PaymentClient paymentClient;

    public Integer createOrder(OrderRequest request) {
        var customer = customerClient.getCustomerByID(request.customerID())
                .orElseThrow(() -> new BusinessException("Order can not be created:: Customer not found " + request.customerID()));

        var products = productClient.purchaseProducts(request.purchaseRequests());

        var order = orderMapper.toOrder(request);

        var savedOrder = orderRepository.save(order);

        request.purchaseRequests()
                .forEach(purchaseRequest -> {
                    var orderLineRequest = orderMapper.toOrderLineRequest(purchaseRequest, savedOrder);
                    orderLineService.createOrderLine(orderLineRequest);
                });

        orderProducer.sendOrderConfirmation(orderMapper.toOrderConfirmation(savedOrder, customer, products));

        paymentClient.createPayment(orderMapper.toPaymentRequest(request, customer));

        return order.getId();
    }

    public List<OrderResponse> getOrders() {
        return orderRepository
                .findAll(Sort.by("id"))
                .stream()
                .map(orderMapper::toOrderResponse)
                .toList();
    }

    public OrderResponse getOrderByID(Integer orderID) {
        var order = orderRepository.findById(orderID)
                .orElseThrow(() -> new EntityNotFoundException("Order not found" + orderID));

        return orderMapper.toOrderResponse(order);
    }

    public void updateOrder(@Valid OrderRequest request) {
        var order = orderRepository
                .findById(request.id())
                .orElseThrow(() -> new EntityNotFoundException("Order not found"));

        mergeOrder(order, request);

        orderRepository.save(order);
    }

    public void deleteOrder(Integer orderID) {
        orderRepository.deleteById(orderID);
    }

    private void mergeOrder(Order order, OrderRequest request) {
        order.setId(request.id());
        order.setReference(request.reference());
        order.setCustomerID(request.customerID());
        order.setPaymentMethod(request.paymentMethod());
        order.setAmount(request.amount());
    }
}
