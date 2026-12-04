package mptc.khay.customer;

import mptc.khay.customer.domain.service.CustomerDomainService;
import mptc.khay.customer.domain.service.CustomerDomainServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// How to configure bean
// 1. Annotation based
// 2. Java based (method)
@Configuration
public class BeanConfiguration {

    @Bean
    public CustomerDomainService customerDomainService() {
        return new CustomerDomainServiceImpl();
    }

}
