package mptc.khay.order.domain.dto;

import mptc.khay.domain.valueobject.BusinessId;
import mptc.khay.domain.valueobject.CustomerId;
import mptc.khay.domain.valueobject.Money;
import mptc.khay.domain.valueobject.StreetAddress;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record CreateOrderCommand(
        UUID customerId,
        UUID businessId,
        BigDecimal price,
        CommandOrderAddress deliveryAddress,
        List<CommandOrderItem> items
) {
}
