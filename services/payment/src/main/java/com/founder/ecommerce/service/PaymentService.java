package com.founder.ecommerce.service;

import com.founder.ecommerce.notification.NotificationProducer;
import com.founder.ecommerce.payment.PaymentMapper;
import com.founder.ecommerce.payment.PaymentRequest;
import com.founder.ecommerce.repository.PaymentRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository repository;

    private final PaymentMapper mapper;

    private final NotificationProducer notificationProducer;


    public Integer createPayment(@Valid PaymentRequest request) {
        var payment = repository.save(mapper.toPayment(request));

        notificationProducer.sendNotification(mapper.toPaymentNotificationRequest(request));

        return payment.getId();
    }


}
