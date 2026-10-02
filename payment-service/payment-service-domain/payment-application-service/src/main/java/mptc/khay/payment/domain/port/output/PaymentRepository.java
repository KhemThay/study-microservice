package mptc.khay.payment.domain.port.output;

import mptc.khay.payment.domain.entity.Payment;

public interface PaymentRepository {
  Payment savePayment(Payment payment);
}
