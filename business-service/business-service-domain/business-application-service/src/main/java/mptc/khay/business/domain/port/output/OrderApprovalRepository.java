package mptc.khay.business.domain.port.output;

import mptc.khay.business.domain.entity.OrderApproval;

public interface OrderApprovalRepository {

    OrderApproval save(OrderApproval orderApproval);

}
