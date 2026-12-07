package mptc.gov.kh.ecommerce.order.domain.port.ouput.publisher;

import mptc.gov.kh.ecommerce.domain.event.publisher.DomainEventPublisher;
import mptc.gov.kh.ecommerce.order.domain.event.OrderCreatedEvent;

public interface OrderCreatedMessagePublisher
        extends DomainEventPublisher<OrderCreatedEvent> {

}
