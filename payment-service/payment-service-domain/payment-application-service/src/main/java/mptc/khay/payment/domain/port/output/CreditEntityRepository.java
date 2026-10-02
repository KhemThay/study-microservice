package mptc.khay.payment.domain.port.output;

import mptc.khay.domain.valueobject.CustomerId;
import mptc.khay.payment.domain.entity.CreditEntry;

public interface CreditEntityRepository  {
    CreditEntry findByCustomerId(CustomerId customerId);

    CreditEntry save(CreditEntry creditEntry);
}
