package mptc.khay.order.domain.usecase;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import mptc.khay.order.domain.entity.Business;
import mptc.khay.order.domain.entity.Order;
import mptc.khay.order.domain.entity.Product;
import mptc.khay.order.domain.event.OrderCreatedEvent;
import mptc.khay.order.domain.exception.OrderDomainException;
import mptc.khay.order.domain.service.OrderDomainService;
import mptc.khay.domain.valueobject.BusinessId;
import mptc.khay.domain.valueobject.Money;
import mptc.khay.domain.valueobject.ProductId;
import mptc.khay.order.domain.dto.CreateOrderCommand;
import mptc.khay.order.domain.dto.CreateOrderResult;
import mptc.khay.order.domain.mapper.OrderDomainMapper;
import mptc.khay.order.domain.port.output.BusinessRepository;
import mptc.khay.order.domain.port.output.CustomerRepository;
import mptc.khay.order.domain.port.output.OrderRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
@Slf4j
@RequiredArgsConstructor
public class CreateOrderUseCase {


    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final BusinessRepository businessRepository;

    private final OrderDomainService orderDomainService;
    private final OrderDomainMapper orderDomainMapper;

    public CreateOrderResult execute(CreateOrderCommand createOrderCommand){
        log.info("executing CreateOrderUseCase: {}", createOrderCommand);

        //validate customer
        customerRepository.findCustomer(createOrderCommand.customerId())
                .orElseThrow(()-> new OrderDomainException("Could not find customer with ID: "+createOrderCommand.customerId()));

        //validate business

        List<Product> products = createOrderCommand.items().stream()
                .map(commandOrderItem -> Product.builder()
                        .id(new ProductId(commandOrderItem.productId()))
                        .price(new Money(commandOrderItem.price()))
                        .build())
                .toList();

        Business business = Business.builder()
                .id(new BusinessId(createOrderCommand.businessId()))
                .products(products)
                .build();

       businessRepository.findBusiness(business)
                .orElseThrow(()-> new OrderDomainException("could not find business with ID: "+createOrderCommand.businessId()));
       log.info("Found business: {}", business);

        Order order = orderDomainMapper.createOrderCommandToOrder(createOrderCommand);
        OrderCreatedEvent orderCreatedEvent = orderDomainService.validateAndInitiateOrder(order, business);
        log.info("Order created event: {}", orderCreatedEvent.getOrder().getId());

        Order saveOrder = orderRepository.saveOrder(order);


        return new CreateOrderResult(UUID.randomUUID());
    }

}
