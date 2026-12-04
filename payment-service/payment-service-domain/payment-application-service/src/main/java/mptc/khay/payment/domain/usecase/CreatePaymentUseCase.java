package mptc.khay.payment.domain.usecase;

import mptc.khay.payment.domain.dto.CreatePaymentCommand;
import mptc.khay.payment.domain.dto.CreatePaymentResult;
import mptc.khay.payment.domain.entity.CreditEntry;
import mptc.khay.payment.domain.entity.CreditHistory;
import mptc.khay.payment.domain.entity.Payment;
import mptc.khay.payment.domain.event.PaymentEvent;
import mptc.khay.payment.domain.exception.PaymentDomainException;
import mptc.khay.payment.domain.mapper.PaymentDomainMapper;
import mptc.khay.payment.domain.port.output.CreditEntryRepository;
import mptc.khay.payment.domain.port.output.CreditHistoryRepository;
import mptc.khay.payment.domain.port.output.PaymentRepository;
import mptc.khay.payment.domain.service.PaymentDomainService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor
public class CreatePaymentUseCase {
  private final PaymentDomainService paymentDomainService;
  private final PaymentRepository paymentRepository;
  private final PaymentDomainMapper paymentDomainMapper;
  private final CreditEntryRepository creditEntryRepository;
  private final CreditHistoryRepository creditHistoryRepository;

  public CreatePaymentResult execute(CreatePaymentCommand createPaymentCommand) {
    log.info("executing CreatePaymentUseCase: {}", createPaymentCommand);

    //1. convert input object by map-struct
    Payment payment = paymentDomainMapper.createPaymentCommandToPayment(createPaymentCommand);

    //2. load customer credit and credit history
    CreditEntry creditEntry = creditEntryRepository.findByCustomerId(payment.getCustomerId())
            .orElseThrow(() -> new PaymentDomainException("Could not find credit entry for customer: "
                    + payment.getCustomerId().value()));
    // mutable copy: the domain service appends the new DEBIT history to this list
    List<CreditHistory> creditHistories = new ArrayList<>(
            creditHistoryRepository.findByCustomerId(payment.getCustomerId()).orElseGet(List::of));
    List<String> failureMessages = new ArrayList<>();

    //3. domain logic (validate → initialize → subtract credit → COMPLETED or FAILED)
    PaymentEvent paymentEvent = paymentDomainService.validateAndInitiatePayment(
            payment, creditEntry, creditHistories, failureMessages);

    //4. save
    Payment savePayment = paymentRepository.save(payment);
    if (savePayment == null) {
      throw new PaymentDomainException("Could not save payment into Database");
    }
    if (failureMessages.isEmpty()) {
      creditEntryRepository.save(creditEntry);
      creditHistoryRepository.save(creditHistories.getLast());
      log.info("Payment {} completed for customer {}", savePayment.getId().value(),
              payment.getCustomerId().value());
    } else {
      log.warn("Payment {} failed: {}", savePayment.getId().value(), paymentEvent.getFailureMessages());
    }

    return new CreatePaymentResult(savePayment.getId().value(), savePayment.getPaymentStatus());
  }
}
