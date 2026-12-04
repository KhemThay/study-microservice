package mptc.khay.payment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EnableJpaRepositories(basePackages = "mptc.khay.payment.persistence")
@EntityScan(basePackages = "mptc.khay.payment.persistence")
@SpringBootApplication(scanBasePackages = "mptc.khay.payment.persistence")
public class PaymentServiceApplication {
    static void main(String[] args) {
        SpringApplication.run(PaymentServiceApplication.class, args);
    }
}
