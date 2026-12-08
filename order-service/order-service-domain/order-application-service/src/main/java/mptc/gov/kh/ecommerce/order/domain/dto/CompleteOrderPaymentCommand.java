package mptc.gov.kh.ecommerce.order.domain.dto;

import lombok.Builder;
import mptc.gov.kh.ecommerce.domain.valueobject.PaymentStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Builder
public record CompleteOrderPaymentCommand(
        String paymentId,
        String orderId,
        String customerId,
        BigDecimal price,
        PaymentStatus paymentStatus,
        Instant createdAt,
        List<String> failureMessages
) {
}