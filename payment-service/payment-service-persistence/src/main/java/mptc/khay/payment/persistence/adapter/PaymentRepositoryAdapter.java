package mptc.khay.payment.persistence.adapter;

import mptc.khay.payment.domain.entity.Payment;
import mptc.khay.payment.domain.port.output.PaymentRepository;
import mptc.khay.payment.persistence.entity.PaymentEntity;
import mptc.khay.payment.persistence.mapper.PaymentPersistenceMapper;
import mptc.khay.payment.persistence.repository.PaymentJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class PaymentRepositoryAdapter implements PaymentRepository {
  private final PaymentJpaRepository paymentJpaRepository;
  private final PaymentPersistenceMapper paymentPersistenceMapper;

  @Override
  public Payment savePayment(Payment payment) {
    PaymentEntity paymentEntity = paymentPersistenceMapper.paymentToPaymentEntity(payment);
    PaymentEntity savedPaymentEntity = paymentJpaRepository.save(paymentEntity);
    return paymentPersistenceMapper.paymentEntityToPayment(savedPaymentEntity);
  }
}
