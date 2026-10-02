package mptc.khay.payment.persistence.adapter;

import mptc.khay.domain.valueobject.CustomerId;
import mptc.khay.payment.domain.entity.CreditEntry;
import mptc.khay.payment.domain.port.output.CreditEntityRepository;
import mptc.khay.payment.persistence.entity.CreditEntryEntity;
import mptc.khay.payment.persistence.mapper.CreditEntryPersistenceMapper;
import mptc.khay.payment.persistence.repository.CreditEntryJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class CreditEntryRepositoryAdapter implements CreditEntityRepository {
  private final CreditEntryJpaRepository creditEntryJpaRepository;
  private final CreditEntryPersistenceMapper creditEntryPersistenceMapper;

  @Override
  public CreditEntry findByCustomerId(CustomerId customerId) {
    return creditEntryJpaRepository.findByCustomerId(customerId.value())
        .map(creditEntryPersistenceMapper::creditEntryEntityToCreditEntry)
        .orElse(null);
  }

  @Override
  public CreditEntry save(CreditEntry creditEntry) {
    CreditEntryEntity creditEntryEntity = creditEntryPersistenceMapper.creditEntryToCreditEntryEntity(creditEntry);
    CreditEntryEntity savedCreditEntryEntity = creditEntryJpaRepository.save(creditEntryEntity);
    return creditEntryPersistenceMapper.creditEntryEntityToCreditEntry(savedCreditEntryEntity);
  }
}
