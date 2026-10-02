package mptc.khay.customer.domain.port.output;


import mptc.khay.domain.valueobject.CustomerId;
import mptc.khay.customer.domain.entity.Customer;

import java.util.Optional;

public interface CustomerRepository {
    Customer save(Customer customer);
    Optional<Customer> findById(CustomerId customerId);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);

}
