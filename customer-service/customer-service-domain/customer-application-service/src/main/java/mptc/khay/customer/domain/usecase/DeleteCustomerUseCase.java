package mptc.khay.customer.domain.usecase;

import mptc.khay.customer.domain.dto.DeleteCustomerCommand;
import mptc.khay.customer.domain.port.output.CustomerRepository;
import mptc.khay.domain.valueobject.CustomerId;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DeleteCustomerUseCase {

    private final CustomerRepository customerRepository;

    public void execute(DeleteCustomerCommand deleteCustomerCommand) {
        CustomerId customerId = new CustomerId(deleteCustomerCommand.customerId());
        customerRepository.deleteById(customerId);
    }

}
