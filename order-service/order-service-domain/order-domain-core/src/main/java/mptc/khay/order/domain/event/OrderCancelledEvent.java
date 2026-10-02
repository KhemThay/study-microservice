package mptc.khay.order.domain.event;

import mptc.khay.order.domain.entity.Order;

import java.time.ZonedDateTime;

public class OrderCancelledEvent extends OrderEvent{
    public OrderCancelledEvent(Order order, ZonedDateTime createdAt){
        super (order, createdAt);
    }
}
