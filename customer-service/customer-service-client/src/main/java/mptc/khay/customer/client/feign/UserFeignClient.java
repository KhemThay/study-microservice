package mptc.khay.customer.client.feign;

import mptc.khay.customer.client.dto.UserResponse;
import mptc.khay.customer.client.fallback.UserFeignClientFallback;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "user-service",
        path = "/api/v1/users",
        fallback = UserFeignClientFallback.class
)
public interface UserFeignClient {

    @GetMapping("/{id}")
    UserResponse getById(@PathVariable String id);

}
