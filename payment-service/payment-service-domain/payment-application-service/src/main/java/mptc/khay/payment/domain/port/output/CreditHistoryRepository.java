package mptc.khay.payment.domain.port.output;

import mptc.khay.payment.domain.entity.CreditHistory;

public interface CreditHistoryRepository {
    CreditHistory save(CreditHistory creditHistory);
}
