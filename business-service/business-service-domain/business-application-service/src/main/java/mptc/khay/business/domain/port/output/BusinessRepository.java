package mptc.khay.business.domain.port.output;

import mptc.khay.business.domain.entity.Business;

import java.util.Optional;

public interface BusinessRepository {

    Optional<Business> findBusinessInformation(Business business);

}
