package mptc.khay.order.domain.usecase;

import mptc.khay.domain.valueobject.BusinessId;
import mptc.khay.domain.valueobject.Money;
import mptc.khay.domain.valueobject.ProductId;
import mptc.khay.order.domain.dto.CreateOrderCommand;
import mptc.khay.order.domain.dto.CreateOrderResult;
import mptc.khay.order.domain.entity.Business;
import mptc.khay.order.domain.entity.Customer;
import mptc.khay.order.domain.entity.Order;
import mptc.khay.order.domain.entity.Product;
import mptc.khay.order.domain.event.OrderCreatedEvent;
import mptc.khay.order.domain.exception.OrderDomainException;
import mptc.khay.order.domain.mapper.OrderDomainMapper;
import mptc.khay.order.domain.port.output.BusinessRepository;
import mptc.khay.order.domain.port.output.CustomerRepository;
import mptc.khay.order.domain.port.output.OrderCreatedMessagePublisher;
import mptc.khay.order.domain.port.output.OrderRepository;
import mptc.khay.order.domain.service.OrderDomainService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@Slf4j // logging
@RequiredArgsConstructor
public class CreateOrderUseCase {

    private final OrderDomainService orderDomainService;
    private final OrderDomainMapper orderDomainMapper;

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final BusinessRepository businessRepository;

    private final OrderCreatedMessagePublisher orderCreatedMessagePublisher;

    //@Transactional
    public CreateOrderResult execute(CreateOrderCommand createOrderCommand) {
        log.info("executing CreateOrderUseCase: {}", createOrderCommand);

        // Validate customer
        customerRepository.findCustomer(createOrderCommand.customerId())
                .orElseThrow(() -> new OrderDomainException("Could not find customer with ID: " + createOrderCommand.customerId()));

        // Validate business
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

        business = businessRepository.findBusiness(business)
                .orElseThrow(() -> new OrderDomainException("Could not find business with ID: " + createOrderCommand.businessId()));

        log.info("Found business: {}", business);

        // Invoke order domain logic
        Order order = orderDomainMapper.createOrderCommandToOrder(createOrderCommand);
        log.info("Order price: {}", order.getPrice().getAmount());
        OrderCreatedEvent orderCreatedEvent = orderDomainService.validateAndInitiateOrder(order, business);
        log.info("Order created event: {}", orderCreatedEvent.getOrder().getId());

        // Save order into database
        Order savedOrder = orderRepository.saveOrder(order);
        if (savedOrder == null) {
            throw  new OrderDomainException("Could not save order into database");
        }

        // Publish order created event
        orderCreatedMessagePublisher.publish(orderCreatedEvent);

        return new CreateOrderResult(savedOrder.getId().value());
    }

}

// INSERT, UPDATE, DELETE -> Command -> TRANSACTION
// SELECT -> Query -> TRANSACTION READ ONLY
// Pattern: CQRS = Command Query Responsibility Segregation