package com.ecommerce.order_service.service;

import com.ecommerce.order_service.clients.ProductsOpenFeignClient;
import com.ecommerce.order_service.dto.OrderDTO;
import com.ecommerce.order_service.repository.OrdersRespository;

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


    public List<OrderDTO> getAllOrders() {

        var orderList =ordersRespository.findAll();

        //just calling the products service using Eureka client and service discovery

        var instance = discoveryClient.getInstances("inventory-service").getFirst();
        String uri=instance.getUri().toString();
        System.out.println("uri:"+uri);
         var productlist= restClient.get().uri(uri+"/products/core/getAllProducts").
                 retrieve().body(String.class);


        System.out.println(productlist);
        System.out.println("open feign client call");


        System.out.println(productsOpenFeignClient.getAllProducts().toString());

        return orderList.stream().map(a->modelMapper.map(a,OrderDTO.class)).toList();



    }

    public OrderDTO getOrderById(Long orderId) {
        var order =ordersRespository.findById(orderId).orElseThrow(()->new RuntimeException("Order Not Found"));
        return modelMapper.map(order,OrderDTO.class);
    }
}
