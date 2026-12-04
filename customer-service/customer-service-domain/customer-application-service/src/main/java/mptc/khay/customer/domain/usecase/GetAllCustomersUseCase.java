package mptc.khay.customer.domain.usecase;

import mptc.khay.commoncore.core.PageResponse;
import mptc.khay.customer.domain.port.output.CustomerResult;
import mptc.khay.customer.domain.dto.GetCustomersQuery;
import mptc.khay.customer.domain.port.output.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class GetAllCustomersUseCase {

    private final CustomerRepository customerRepository;

    public PageResponse<CustomerResult> execute(GetCustomersQuery query) {
        log.info("Executing GetAllCustomersUseCase: {}", query);
        return customerRepository.findAll(query.page(), query.size());
    }
}
