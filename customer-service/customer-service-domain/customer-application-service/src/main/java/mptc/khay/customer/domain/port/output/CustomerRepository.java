package mptc.khay.customer.domain.port.output;

import mptc.khay.commoncore.core.PageResponse;
import mptc.khay.customer.domain.port.output.CustomerResult;
import mptc.khay.customer.domain.entity.Customer;
import mptc.khay.domain.valueobject.CustomerId;

import java.util.Optional;

public interface CustomerRepository {

    PageResponse<CustomerResult> findAll(int page, int size);

    CustomerResult save(Customer customer);

    Optional<Customer> findById(CustomerId customerId);

    Optional<CustomerResult> findByIdWithCache(CustomerId customerId);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    void deleteById(CustomerId customerId);

}
