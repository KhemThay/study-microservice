package mptc.khay.order.domain.port.output;

import mptc.khay.domain.event.publisher.DomainEventPublisher;
import mptc.khay.order.domain.event.OrderCreatedEvent;

public interface OrderCreatedMessagePublisher
        extends DomainEventPublisher<OrderCreatedEvent> {

}
