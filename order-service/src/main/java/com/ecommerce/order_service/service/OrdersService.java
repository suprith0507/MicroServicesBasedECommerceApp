package com.ecommerce.order_service.service;

import com.ecommerce.order_service.clients.ProductsOpenFeignClient;
import com.ecommerce.order_service.dto.OrderDTO;
import com.ecommerce.order_service.repository.OrdersRespository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.cloud.client.discovery.DiscoveryClient;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrdersService {

    private final OrdersRespository ordersRespository;
    private final ModelMapper modelMapper;
    private final DiscoveryClient discoveryClient;
    private final RestClient restClient;
    private final ProductsOpenFeignClient productsOpenFeignClient;

    //@Retry(name="retryProductsCall",fallbackMethod = "getAllOrdersFallback")
    //@RateLimiter(name="ratelimitProductsCall",fallbackMethod = "getAllOrdersFallback")
    @CircuitBreaker(name="circuitBreakProductCall",fallbackMethod = "getAllOrdersFallback")
    public List<OrderDTO> getAllOrders() {

        System.out.println("getAllOrders called");
        var orderList =ordersRespository.findAll();

        //just calling the products service using Eureka client and service discovery

       // var instances = discoveryClient.getInstances("inventory-service");
       // if(instances == null || instances.isEmpty()) throw new RuntimeException("Product service down");

         //   String uri=instances.getFirst().getUri().toString();
          //  System.out.println("uri:"+uri);
           // var productlist= restClient.get().uri(uri+"/products/core/getAllProducts").
           //         retrieve().body(String.class);
          //
        //
        //  System.out.println(productlist);


        System.out.println("open feign client call");
        System.out.println(productsOpenFeignClient.getAllProducts().toString());

        return orderList.stream().map(a->modelMapper.map(a,OrderDTO.class)).toList();



    }

    public List<OrderDTO> getAllOrdersFallback(Throwable throwable) {
        System.out.println("getAllOrdersFallback {} " +throwable.getLocalizedMessage());
        return  List.of(new OrderDTO());
    }

    public OrderDTO getOrderById(Long orderId) {
        var order =ordersRespository.findById(orderId).orElseThrow(()->new RuntimeException("Order Not Found"));
        return modelMapper.map(order,OrderDTO.class);
    }
}
