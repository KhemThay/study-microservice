package mptc.khay.order.persistence.adapter;

import lombok.RequiredArgsConstructor;
import mptc.khay.order.domain.entity.Business;
import mptc.khay.order.domain.port.output.BusinessRepository;
import mptc.khay.order.persistence.entities.BusinessEntity;
import mptc.khay.order.persistence.mapper.BusinessPersistenceMapper;
import mptc.khay.order.persistence.mapper.OrderPersistenceMapper;
import mptc.khay.order.persistence.repository.BusinessJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class BusinessRepositoryAdapter implements BusinessRepository {

    private final BusinessJpaRepository businessJpaRepository;
    private final OrderPersistenceMapper orderPersistenceMapper;
    private final BusinessPersistenceMapper businessPersistenceMapper;

//    @Override
//    public Optional<Business> findBusiness(UUID businessId) {
//        List<BusinessEntity> businessEntities = businessJpaRepository.findByBusinessId(businessId);
//        if (businessEntities.isEmpty()) {
//            return Optional.empty();
//        }
//        return Optional.of(orderPersistenceMapper.businessEntitiesToBusiness(businessEntities));
//    }

    @Override
    public Optional<Business> findBusiness(Business business){
        List<UUID> businessProducts = businessPersistenceMapper.businessToBusinessProducts(business);

        List<BusinessEntity> businessEntities = businessJpaRepository.findByBusinessIdAndProductIdIn(
                business.getId().value(),
                businessProducts
        );

        return Optional.of(businessPersistenceMapper.businessEntityToBusiness(businessEntities));
    }
}
