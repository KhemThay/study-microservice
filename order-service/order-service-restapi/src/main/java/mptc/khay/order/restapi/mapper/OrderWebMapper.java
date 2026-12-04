package mptc.khay.order.restapi.mapper;

import mptc.khay.order.domain.dto.CreateOrderCommand;
import mptc.khay.order.domain.dto.CreateOrderResult;
import mptc.khay.order.restapi.dto.OrderCreateRequest;
import mptc.khay.order.restapi.dto.OrderCreateResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderWebMapper {

    // Source = OrderCreateRequest
    // Target = CreateOrderCommand
    @Mapping(source = "orderAddress", target = "deliveryAddress")
    CreateOrderCommand orderCreateRequestToCreateOrderCommand(
            OrderCreateRequest orderCreateRequest
    );

    OrderCreateResponse createOrderResultToOrderCreateResponse(
            CreateOrderResult createOrderResult
    );

}
