package mptc.khay.order.domain.port.output;

import mptc.khay.order.domain.entity.Business;

import java.util.Optional;

public interface BusinessRepository {

    Optional<Business> findBusiness(Business business);

}
