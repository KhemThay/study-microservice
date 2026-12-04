package mptc.khay.customer.restapi.controller;

import mptc.khay.commoncore.core.PageResponse;
import mptc.khay.customer.client.dto.UserResponse;
import mptc.khay.customer.client.feign.UserFeignClient;
import mptc.khay.customer.domain.port.output.CustomerResult;
import mptc.khay.customer.domain.dto.GetCustomersQuery;
import mptc.khay.customer.domain.usecase.GetAllCustomersUseCase;
import mptc.khay.customer.domain.usecase.GetCustomerByIdUseCase;
import mptc.khay.customer.restapi.dto.CustomerResponse;
import mptc.khay.customer.restapi.mapper.CustomerWebMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerQueryController {

    private final UserFeignClient userFeignClient;
    private final GetAllCustomersUseCase getAllCustomersUseCase;
    private final GetCustomerByIdUseCase getCustomerByIdUseCase;
    private final CustomerWebMapper customerWebMapper;


    @GetMapping("/{id}")
    public CustomerResponse getByIdWithCache(@PathVariable UUID id) {
        CustomerResult result = getCustomerByIdUseCase.execute(id);
        return customerWebMapper.toCustomerResponse(result);
    }


    @GetMapping
    public PageResponse<CustomerResponse> getAll(
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "25") int size
    ) {
        PageResponse<CustomerResult> result = getAllCustomersUseCase.execute(new GetCustomersQuery(page, size));
        return customerWebMapper.toCustomerResponse(result);
    }


    @GetMapping("/check-user/{userId}")
    public UserResponse checkUser(@PathVariable String userId) {
        return userFeignClient.getById(userId);
    }

}
