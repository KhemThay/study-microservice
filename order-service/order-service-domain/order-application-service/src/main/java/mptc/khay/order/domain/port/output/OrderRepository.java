package mptc.khay.order.domain.port.output;

import mptc.khay.order.domain.entity.Order;

public interface OrderRepository {

    Order saveOrder(Order order);

}
