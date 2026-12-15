package mptc.gov.kh.ecommerce.payment.domain.ports.output.message;

import mptc.gov.kh.ecommerce.domain.event.publisher.DomainEventPublisher;
import mptc.gov.kh.ecommerce.payment.domain.event.PaymentCompletedEvent;

public interface PaymentCompletedMessagePublisher extends DomainEventPublisher<PaymentCompletedEvent> {
}
