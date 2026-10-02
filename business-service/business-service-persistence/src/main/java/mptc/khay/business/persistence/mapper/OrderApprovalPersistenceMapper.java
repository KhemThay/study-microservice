package mptc.khay.business.persistence.mapper;

import mptc.khay.business.domain.entity.OrderApproval;
import mptc.khay.business.persistence.entity.OrderApprovalEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderApprovalPersistenceMapper {

    @Mapping(source = "id.value", target = "id")
    @Mapping(source = "businessId.value", target = "businessId")
    @Mapping(source = "orderId.value", target = "orderId")
    @Mapping(source = "approvalStatus", target = "status")
    OrderApprovalEntity orderApprovalToOrderApprovalEntity(OrderApproval orderApproval);

    @Mapping(target = "id.value", source = "id")
    @Mapping(target = "businessId.value", source = "businessId")
    @Mapping(target = "orderId.value", source = "orderId")
    @Mapping(target = "approvalStatus", source = "status")
    OrderApproval orderApprovalEntityToOrderApproval(OrderApprovalEntity orderApprovalEntity);

}
