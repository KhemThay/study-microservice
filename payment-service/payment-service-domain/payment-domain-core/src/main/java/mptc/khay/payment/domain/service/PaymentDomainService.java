package mptc.khay.payment.domain.service;

import mptc.khay.payment.domain.entity.CreditHistory;
import mptc.khay.payment.domain.entity.Payment;
import mptc.khay.domain.valueobject.PaymentStatus;
import mptc.khay.payment.domain.entity.CreditEntry;

public interface PaymentDomainService {
  CreditHistory validateAndInitiatePayment(Payment payment, CreditEntry creditEntry);

  void updatePaymentStatus(Payment payment, PaymentStatus newPaymentStatus);
}
