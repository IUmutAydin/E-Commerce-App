package com.founder.ecommerce.email;

import com.founder.ecommerce.kafka.order.Product;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.founder.ecommerce.email.EmailTemplate.ORDER_CONFIRMATION;
import static com.founder.ecommerce.email.EmailTemplate.PAYMENT_CONFIRMATION;
import static java.nio.charset.StandardCharsets.*;
import static org.springframework.mail.javamail.MimeMessageHelper.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender javaMailSender;

    private final SpringTemplateEngine springTemplateEngine;

    @Async
    public void sendPaymentSuccessEmail(
            String destinationEmail,
            String customerName,
            String orderReference,
            BigDecimal amount
    ) throws MessagingException {
        var message = javaMailSender.createMimeMessage();


        var helper = new MimeMessageHelper(message, MULTIPART_MODE_RELATED, UTF_8.name());

        final String templateName = PAYMENT_CONFIRMATION.getTemplate();

        Map<String, Object> vars = new HashMap<>();

        vars.put("customerName", customerName);
        vars.put("orderReference", orderReference);
        vars.put("amount", amount);

        Context context = new Context();
        context.setVariables(vars);

        helper.setSubject(PAYMENT_CONFIRMATION.getSubject());

        try {
            String htmlTemplate = springTemplateEngine.process(templateName, context);
            helper.setText(htmlTemplate, true);
            helper.setTo(destinationEmail);
            javaMailSender.send(message);
            log.info("INFO - Email successfully sent to %s with template %s", destinationEmail, templateName);
        } catch (MessagingException e) {
            log.info("WARNING - Can not send email to {}", destinationEmail);
        }
    }

    @Async
    public void sendOrderSuccessEmail(
            String destinationEmail,
            String customerName,
            String orderReference,
            BigDecimal amount,
            List<Product> products
    ) throws MessagingException {
        var message = javaMailSender.createMimeMessage();


        var helper = new MimeMessageHelper(message, MULTIPART_MODE_RELATED, UTF_8.name());

        final String templateName = ORDER_CONFIRMATION.getTemplate();

        Map<String, Object> vars = new HashMap<>();

        vars.put("customerName", customerName);
        vars.put("orderReference", orderReference);
        vars.put("amount", amount);
        vars.put("products", products);

        Context context = new Context();
        context.setVariables(vars);

        helper.setSubject(ORDER_CONFIRMATION.getSubject());

        try {
            String htmlTemplate = springTemplateEngine.process(templateName, context);
            helper.setText(htmlTemplate, true);
            helper.setTo(destinationEmail);
            javaMailSender.send(message);
            log.info("INFO - Email successfully sent to %s with template %s", destinationEmail, templateName);
        } catch (MessagingException e) {
            log.info("WARNING - Can not send email to {}", destinationEmail);
        }
    }

}
