package mptc.khay.customer.domain.service;

import mptc.khay.domain.valueobject.Email;
import mptc.khay.domain.valueobject.PhoneNumber;
import mptc.khay.customer.domain.entity.Customer;
import mptc.khay.customer.domain.event.CustomerCreatedEvent;
import mptc.khay.customer.domain.event.CustomerDeactivatedEvent;
import mptc.khay.customer.domain.event.CustomerUpdatedEvent;


public interface CustomerDomainService {
    CustomerCreatedEvent validateAndInitiateCustomer(Customer customer);

    CustomerUpdatedEvent updateCustomer(Customer customer, String familyName, String givenName,
                                        Email email, PhoneNumber phoneNumber);

    CustomerDeactivatedEvent deactivateCustomer(Customer customer);
}
