package mptc.khay.customer.domain.exception;

import mptc.khay.customer.domain.exception.CustomerDomainException;

public class CustomerNotFoundException extends CustomerDomainException {

    public CustomerNotFoundException(String message) {
        super(message);
    }
}
