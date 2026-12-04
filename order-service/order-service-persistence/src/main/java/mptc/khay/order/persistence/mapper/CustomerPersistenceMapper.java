package mptc.khay.order.persistence.mapper;

import mptc.khay.order.domain.entity.Customer;
import mptc.khay.order.persistence.entities.CustomerEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CustomerPersistenceMapper {

    @Mapping(source = "id", target = "id.value")
    Customer customerEntityToCustomer(CustomerEntity customerEntity);


}
