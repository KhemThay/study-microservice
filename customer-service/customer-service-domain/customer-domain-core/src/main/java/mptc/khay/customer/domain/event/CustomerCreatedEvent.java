package mptc.khay.customer.domain.event;

import lombok.Getter;
import mptc.khay.customer.domain.entity.Customer;

import java.time.ZonedDateTime;

@Getter
public class CustomerCreatedEvent extends CustomerEvent{
    private final ZonedDateTime createdAt;

    public CustomerCreatedEvent(Customer customer, ZonedDateTime createdAt){
        super(customer);
        this.createdAt = createdAt;
    }

}
