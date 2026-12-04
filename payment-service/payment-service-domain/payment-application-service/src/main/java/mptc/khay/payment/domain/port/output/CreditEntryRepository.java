package mptc.khay.payment.domain.port.output;

import mptc.khay.domain.valueobject.CustomerId;
import mptc.khay.payment.domain.entity.CreditEntry;

import java.util.Optional;

public interface CreditEntryRepository {

    CreditEntry save(CreditEntry creditEntry);

    Optional<CreditEntry> findByCustomerId(CustomerId customerId);
}
