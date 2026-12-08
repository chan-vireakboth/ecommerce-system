package mptc.gov.kh.ecommerce.order.domain.port.ouput.repository;

import mptc.gov.kh.ecommerce.domain.valueobject.OrderId;
import mptc.gov.kh.ecommerce.order.domain.entity.Order;

import java.util.Optional;

public interface OrderRepository {

    Order saveOrder(Order order);
    Optional<Order> findById(OrderId orderId);

}
