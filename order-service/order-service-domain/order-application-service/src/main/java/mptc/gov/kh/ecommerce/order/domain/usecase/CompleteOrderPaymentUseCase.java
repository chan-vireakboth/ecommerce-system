package mptc.gov.kh.ecommerce.order.domain.usecase;

import mptc.gov.kh.ecommerce.domain.valueobject.OrderId;
import mptc.gov.kh.ecommerce.order.domain.dto.CompleteOrderPaymentCommand;
import mptc.gov.kh.ecommerce.order.domain.entity.Order;
import mptc.gov.kh.ecommerce.order.domain.event.OrderPaidEvent;
import mptc.gov.kh.ecommerce.order.domain.exception.OrderDomainException;
import mptc.gov.kh.ecommerce.order.domain.port.ouput.repository.OrderRepository;
import mptc.gov.kh.ecommerce.order.domain.service.OrderDomainService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Slf4j
@RequiredArgsConstructor
public class CompleteOrderPaymentUseCase {

    private final OrderRepository orderRepository;
    private final OrderDomainService orderDomainService;

    public void execute(CompleteOrderPaymentCommand completeOrderPaymentCommand) {
        log.info("Complete order payment");
        Order order = orderRepository.findById(new OrderId(UUID.fromString(completeOrderPaymentCommand.orderId())))
                .orElseThrow(() -> new OrderDomainException("Order could not be found!"));
        OrderPaidEvent orderPaidEvent = orderDomainService.payOrder(order);
        log.info("Order paid event: {}", orderPaidEvent);
        orderRepository.saveOrder(order);
    }

}
