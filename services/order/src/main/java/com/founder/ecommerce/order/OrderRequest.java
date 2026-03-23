package com.founder.ecommerce.order;

import com.founder.ecommerce.product.PurchaseRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.List;

public record OrderRequest(
    Integer id,

    String reference,

    @Positive(message = "Amount should be positive")
    BigDecimal amount,

    @NotNull(message = "Payment method is required")
    PaymentMethod paymentMethod,

    @NotNull(message = "Customer ID is required")
    @NotEmpty(message = "Customer ID should not be empty")
    @NotBlank(message = "Customer ID should not be blank")
    String customerID,

    @NotEmpty(message = "Purchase requests should not be empty")
    List<PurchaseRequest> purchaseRequests
) {
}
