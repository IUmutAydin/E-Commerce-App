package com.founder.ecommerce.order;

import com.founder.ecommerce.customer.CustomerResponse;
import com.founder.ecommerce.payment.PaymentRequest;
import com.founder.ecommerce.product.PurchaseRequest;
import com.founder.ecommerce.product.PurchaseResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderMapper {

    public Order toOrder(OrderRequest request) {
        return Order.builder()
                .id(request.id())
                .customerID(request.customerID())
                .reference(request.reference())
                .paymentMethod(request.paymentMethod())
                .amount(request.amount())
                .build();
    }

    public OrderResponse toOrderResponse(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getReference(),
                order.getPaymentMethod(),
                order.getAmount(),
                order.getCustomerID()
        );
    }

    public OrderLineRequest toOrderLineRequest(PurchaseRequest request, Order order) {
        return new OrderLineRequest(
                null,
                request.productID(),
                order.getId(),
                request.quantity()
        );
    }

    public OrderLine toOrderLine(OrderLineRequest request) {
        return OrderLine.builder()
                .id(request.id())
                .productID(request.productID())
                .quantity(request.quantity())
                .build();
    }

    public OrderConfirmation toOrderConfirmation(Order order, CustomerResponse customerResponse, List<PurchaseResponse> purchaseResponses) {
        return new OrderConfirmation(
                order.getReference(),
                order.getPaymentMethod(),
                order.getAmount(),
                customerResponse,
                purchaseResponses
        );
    }

    public OrderLineResponse toOrderLineResponse(OrderLine orderLine) {
        return new OrderLineResponse(
                orderLine.getId(),
                orderLine.getProductID(),
                orderLine.getQuantity()
        );
    }

    public PaymentRequest toPaymentRequest(OrderRequest request, CustomerResponse customerResponse) {
        return new PaymentRequest(
                request.amount(),
                request.paymentMethod(),
                request.id(),
                request.reference(),
                customerResponse
        );
    }
}
