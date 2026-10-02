package mptc.khay.customer.restapi.mapper;

import mptc.khay.customer.domain.dto.CreateCustomerCommand;
import mptc.khay.customer.domain.dto.CreateCustomerResult;
import mptc.khay.customer.domain.dto.UpdateCustomerCommand;
import mptc.khay.customer.domain.dto.UpdateCustomerResult;
import mptc.khay.customer.restapi.dto.CustomerCreateRequest;
import mptc.khay.customer.restapi.dto.CustomerCreateResponse;
import mptc.khay.customer.restapi.dto.CustomerUpdateRequest;
import mptc.khay.customer.restapi.dto.CustomerUpdateResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.UUID;

@Mapper(componentModel = "spring")
public interface CustomerWebMapper {
    CreateCustomerCommand customerCreateRequestToCreateCustomerCommand(CustomerCreateRequest customerCreateRequest);
    CustomerCreateResponse createCustomerResultToCustomerCreateResponse(CreateCustomerResult createCustomerResult);
    
    // customerId comes from the path, the rest from the request body
    @Mapping(source = "customerId", target = "customerId")
    UpdateCustomerCommand customerUpdateRequestToUpdateCustomerCommand(UUID customerId, CustomerUpdateRequest customerUpdateRequest);
    CustomerUpdateResponse updateCustomerResultToCustomerUpdateResponse(UpdateCustomerResult updateCustomerResult);
}
