package com.founder.ecommerce.order;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@EntityListeners(AuditingEntityListener.class)
@Table(name = "customer_order")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String reference;

    private BigDecimal amount;

    @Enumerated(value = EnumType.STRING)
    private PaymentMethod paymentMethod;

    private String customerID;

    @OneToMany(mappedBy = "order")
    private List<OrderLine> orderLines;

    @CreatedDate()
    @Column(updatable = false, nullable = false)
    private LocalDateTime creationTime;

    @LastModifiedDate
    @Column(insertable = false)
    private LocalDateTime lastModificationTime;
}
