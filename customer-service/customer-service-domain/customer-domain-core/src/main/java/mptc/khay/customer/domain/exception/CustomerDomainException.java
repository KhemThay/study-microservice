package mptc.khay.customer.domain.exception;

import mptc.khay.domain.exception.DomainException;

public class CustomerDomainException extends DomainException {

    public CustomerDomainException(String message, Throwable cause) {
        super(message, cause);
    }

    public CustomerDomainException(String message) {
        super(message);
    }
}
