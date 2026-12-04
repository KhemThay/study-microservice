package mptc.khay.order.persistence.adapter;

import mptc.khay.order.domain.entity.Customer;
import mptc.khay.order.domain.port.output.CustomerRepository;
import mptc.khay.order.persistence.mapper.CustomerPersistenceMapper;
import mptc.khay.order.persistence.mapper.OrderPersistenceMapper;
import mptc.khay.order.persistence.repository.CustomerJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class CustomerRepositoryAdapter implements CustomerRepository {

    private final CustomerJpaRepository customerJpaRepository;
    private final CustomerPersistenceMapper customerPersistenceMapper;

    @Override
    public Optional<Customer> findCustomer(UUID customerId) {
        return customerJpaRepository.findById(customerId)
                .map(customerPersistenceMapper::customerEntityToCustomer);
    }

}
