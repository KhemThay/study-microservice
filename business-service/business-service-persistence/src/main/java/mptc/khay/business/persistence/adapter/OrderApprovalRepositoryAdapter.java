package mptc.khay.business.persistence.adapter;

import mptc.khay.business.domain.entity.OrderApproval;
import mptc.khay.business.domain.port.output.OrderApprovalRepository;
import mptc.khay.business.persistence.entity.OrderApprovalEntity;
import mptc.khay.business.persistence.mapper.OrderApprovalPersistenceMapper;
import mptc.khay.business.persistence.repository.OrderApprovalJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class OrderApprovalRepositoryAdapter implements OrderApprovalRepository {

    private final OrderApprovalJpaRepository orderApprovalJpaRepository;
    private final OrderApprovalPersistenceMapper orderApprovalPersistenceMapper;

    @Override
    public OrderApproval save(OrderApproval orderApproval) {
        OrderApprovalEntity orderApprovalEntity = orderApprovalPersistenceMapper.orderApprovalToOrderApprovalEntity(orderApproval);

        return orderApprovalPersistenceMapper.orderApprovalEntityToOrderApproval(orderApprovalJpaRepository.save(orderApprovalEntity));
    }
}
