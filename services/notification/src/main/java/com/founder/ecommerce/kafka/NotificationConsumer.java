package com.founder.ecommerce.kafka;

import com.founder.ecommerce.email.EmailService;
import com.founder.ecommerce.kafka.order.OrderConfirmation;
import com.founder.ecommerce.kafka.payment.PaymentConfirmation;
import com.founder.ecommerce.notification.Notification;
import com.founder.ecommerce.notification.NotificationType;
import com.founder.ecommerce.notification.repository.NotificationRepository;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationConsumer {

    private final NotificationRepository notificationRepository;

    private final EmailService emailService;

    @KafkaListener(topics = "payment-topic")
    public void consumePaymentSuccessNotification(PaymentConfirmation paymentConfirmation) throws MessagingException {
        log.info(String.format("Consuming the message from payment-topic Topic:: %s", paymentConfirmation));

        notificationRepository.save(Notification
                .builder()
                .notificationType(NotificationType.PAYMENT_CONFIRMATION)
                .notificationTime(LocalDateTime.now())
                .paymentConfirmation(paymentConfirmation)
                .build());

        var customerName = paymentConfirmation.customerFirstName() + " " + paymentConfirmation.customerLastName();

        emailService.sendPaymentSuccessEmail(
                paymentConfirmation.customerEmail(),
                customerName,
                paymentConfirmation.orderReference(),
                paymentConfirmation.amount()
        );
    }

    @KafkaListener(topics = "order-topic")
    public void consumeOrderSuccessNotification(OrderConfirmation orderConfirmation) throws MessagingException {
        log.info(String.format("Consuming the message from order-topic Topic:: %s", orderConfirmation));

        notificationRepository.save(Notification
                .builder()
                .notificationType(NotificationType.ORDER_CONFIRMATION)
                .notificationTime(LocalDateTime.now())
                .orderConfirmation(orderConfirmation)
                .build());

        var customerName = orderConfirmation.customer().firstName() + " " + orderConfirmation.customer().lastName();

        emailService.sendOrderSuccessEmail(
                orderConfirmation.customer().email(),
                customerName,
                orderConfirmation.orderReference(),
                orderConfirmation.amount(),
                orderConfirmation.products()
        );
    }
}
