package com.ecommerce.order_service.FeignClient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "order-service")
public interface PaymentServiceCall {

    @GetMapping("/payment/process")
     String processPayment();
}
