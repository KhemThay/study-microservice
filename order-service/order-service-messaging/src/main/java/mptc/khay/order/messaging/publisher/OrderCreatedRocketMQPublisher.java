package mptc.khay.order.messaging.publisher;

import mptc.khay.order.domain.event.OrderCreatedEvent;
import mptc.khay.order.domain.port.output.OrderCreatedMessagePublisher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderCreatedRocketMQPublisher implements OrderCreatedMessagePublisher {
    @Override
    public void publish(OrderCreatedEvent domainEvent) {
        log.info("Order created event published: {}", domainEvent);
    }
}
