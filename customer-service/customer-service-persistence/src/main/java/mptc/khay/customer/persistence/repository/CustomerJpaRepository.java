package mptc.khay.customer.persistence.repository;

import mptc.khay.customer.persistence.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CustomerJpaRepository extends JpaRepository<CustomerEntity, UUID> {
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}
