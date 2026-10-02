package mptc.khay.business.domain.service;

import mptc.khay.business.domain.entity.Business;
import mptc.khay.business.domain.event.OrderApprovalEvent;

import java.util.List;

public interface BusinessDomainService {
    OrderApprovalEvent validateOrder(Business business, List<String> failureMessages);
}
