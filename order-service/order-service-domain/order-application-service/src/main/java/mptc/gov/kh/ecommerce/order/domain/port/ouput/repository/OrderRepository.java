package mptc.gov.kh.ecommerce.order.domain.port.ouput.repository;

import mptc.gov.kh.ecommerce.order.domain.entity.Order;

public interface OrderRepository {

    Order saveOrder(Order order);

}
