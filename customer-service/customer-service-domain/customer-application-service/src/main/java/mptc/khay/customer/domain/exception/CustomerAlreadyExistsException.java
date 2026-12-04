package mptc.khay.customer.domain.exception;

import mptc.khay.customer.domain.exception.CustomerDomainException;

public class CustomerAlreadyExistsException extends CustomerDomainException {

    public CustomerAlreadyExistsException(String message) {
        super(message);
    }
}
