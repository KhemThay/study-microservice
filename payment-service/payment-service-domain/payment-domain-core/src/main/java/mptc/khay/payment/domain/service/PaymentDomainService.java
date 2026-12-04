package mptc.khay.payment.domain.service;

import mptc.khay.payment.domain.entity.CreditEntry;
import mptc.khay.payment.domain.entity.CreditHistory;
import mptc.khay.payment.domain.entity.Payment;
import mptc.khay.payment.domain.event.PaymentEvent;

import java.util.List;

public interface PaymentDomainService {

    PaymentEvent validateAndInitiatePayment(Payment payment,
                                            CreditEntry creditEntry,
                                            List<CreditHistory> creditHistories,
                                            List<String> failureMessages);

    PaymentEvent validateAndCancelPayment(Payment payment,
                                          CreditEntry creditEntry,
                                          List<CreditHistory> creditHistories,
                                          List<String> failureMessages);
}
