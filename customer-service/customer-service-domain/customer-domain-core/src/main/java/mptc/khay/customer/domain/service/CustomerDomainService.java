package mptc.khay.customer.domain.service;

import mptc.khay.customer.domain.entity.Customer;
import mptc.khay.customer.domain.event.CustomerCreatedEvent;
import mptc.khay.customer.domain.event.CustomerDeactivatedEvent;
import mptc.khay.customer.domain.event.CustomerUpdatedEvent;

public interface CustomerDomainService {

    CustomerCreatedEvent validateAndInitiateCustomer(Customer customer);

    CustomerUpdatedEvent updateCustomer(Customer customer);

    CustomerDeactivatedEvent deactivateCustomer(Customer customer);

}
