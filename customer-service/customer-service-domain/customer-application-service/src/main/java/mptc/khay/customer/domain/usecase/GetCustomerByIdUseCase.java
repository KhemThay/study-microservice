package mptc.khay.customer.domain.usecase;

import mptc.khay.customer.domain.port.output.CustomerResult;
import mptc.khay.customer.domain.entity.Customer;
import mptc.khay.customer.domain.exception.CustomerDomainException;
import mptc.khay.customer.domain.mapper.CustomerDomainMapper;
import mptc.khay.customer.domain.port.output.CustomerRepository;
import mptc.khay.domain.valueobject.CustomerId;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class GetCustomerByIdUseCase {

    private final CustomerRepository customerRepository;
    private final CustomerDomainMapper customerDomainMapper;

    public CustomerResult execute(UUID id) {
        return customerRepository.findByIdWithCache(new CustomerId(id))
                .orElseThrow(() -> new CustomerDomainException("Customer not found"));
    }

}
