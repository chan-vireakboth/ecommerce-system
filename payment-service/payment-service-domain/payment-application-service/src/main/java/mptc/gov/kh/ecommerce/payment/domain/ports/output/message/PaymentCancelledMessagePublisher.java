package mptc.gov.kh.ecommerce.payment.domain.ports.output.message;

import mptc.gov.kh.ecommerce.domain.event.publisher.DomainEventPublisher;
import mptc.gov.kh.ecommerce.payment.domain.event.PaymentCancelledEvent;

public interface PaymentCancelledMessagePublisher extends DomainEventPublisher<PaymentCancelledEvent> {
}
