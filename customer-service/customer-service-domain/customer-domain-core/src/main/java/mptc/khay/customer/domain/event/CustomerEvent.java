package mptc.khay.customer.domain.event;

import mptc.khay.customer.domain.entity.Customer;
import mptc.khay.domain.event.DomainEvent;

public abstract class CustomerEvent implements DomainEvent<Customer> {
    private final Customer customer;

    public CustomerEvent(Customer customer){
        this.customer = customer;
    }

    public Customer getCustomer() {
        return customer;
    }

}
