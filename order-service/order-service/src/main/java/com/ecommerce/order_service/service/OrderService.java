package com.ecommerce.order_service.service;

import com.ecommerce.order_service.FeignClient.PaymentServiceCall;
import com.ecommerce.order_service.model.Order;
import com.ecommerce.order_service.repository.OrderRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import jdk.dynalink.linker.LinkerServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    OrderRepository orderRepository;
    PaymentServiceCall paymentServiceCall;
    @Autowired
    public OrderService(OrderRepository orderRepository,
                        PaymentServiceCall paymentServiceCall){
        this.orderRepository=orderRepository;
        this.paymentServiceCall=paymentServiceCall;
    }
    @CircuitBreaker(
            name = "paymentService",
            fallbackMethod = "fallbackPayment"
    )

    public Order placeOrder(Order order){
        String paymentStatus = paymentServiceCall.processPayment();
        order.setStatus(paymentStatus);
        return orderRepository.save(order);
    }
    public List<Order> getAllOrders(){
        return orderRepository.findAll();
    }
    public Order fallbackPayment(Order order,
                                 Exception ex){

        order.setStatus("PAYMENT_SERVICE_DOWN");

        return orderRepository.save(order);
    }

}
