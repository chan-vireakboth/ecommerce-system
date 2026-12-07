package mptc.gov.kh.ecommerce.payment.domain.dto;

import mptc.gov.kh.ecommerce.domain.valueobject.PaymentOrderStatus;

import java.math.BigDecimal;
import java.util.UUID;

public record CreatePaymentCommand(
        UUID paymentId,
        UUID orderId,
        UUID customerId,
        BigDecimal price,
        PaymentOrderStatus paymentOrderStatus
) {
}
