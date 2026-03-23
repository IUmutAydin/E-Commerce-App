package com.founder.ecommerce.payment;

import com.founder.ecommerce.notification.PaymentNotificationRequest;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

@Service
public class PaymentMapper {
    public Payment toPayment(@Valid PaymentRequest request) {
        return Payment
                .builder()
                .amount(request.amount())
                .paymentMethod(request.paymentMethod())
                .orderID(request.orderID())
                .build();
    }

    public PaymentNotificationRequest toPaymentNotificationRequest(PaymentRequest request) {
        return new PaymentNotificationRequest(
                request.orderReference(),
                request.amount(),
                request.paymentMethod(),
                request.customer().firstName(),
                request.customer().lastName(),
                request.customer().email()
        );
    }
}
