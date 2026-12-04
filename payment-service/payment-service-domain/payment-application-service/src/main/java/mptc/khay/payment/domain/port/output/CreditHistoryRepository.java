package mptc.khay.payment.domain.port.output;

import mptc.khay.domain.valueobject.CustomerId;
import mptc.khay.payment.domain.entity.CreditHistory;

import java.util.List;
import java.util.Optional;

public interface CreditHistoryRepository {

    CreditHistory save(CreditHistory creditHistory);

    Optional<List<CreditHistory>> findByCustomerId(CustomerId customerId);
}
