package mptc.khay.domain.event.publisher;

import mptc.khay.domain.event.DomainEvent;

public interface DomainEventPublisher<T extends DomainEvent> {
    void publish(T domainEvent);
}
