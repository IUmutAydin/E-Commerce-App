package com.founder.ecommerce.notification;

import com.founder.ecommerce.kafka.order.OrderConfirmation;
import com.founder.ecommerce.kafka.payment.PaymentConfirmation;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
@Document
public class Notification {

    @Id
    private String id;

    private NotificationType notificationType;

    private LocalDateTime notificationTime;

    private OrderConfirmation orderConfirmation;

    private PaymentConfirmation paymentConfirmation;

}
