package com.ecommerce.order_service.service;

import com.ecommerce.order_service.dto.OrderDTO;
import com.ecommerce.order_service.repository.OrdersRespository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrdersService {

    private final OrdersRespository ordersRespository;
    private final ModelMapper modelMapper;

    public List<OrderDTO> getAllOrders() {

        var orderList =ordersRespository.findAll();

        return orderList.stream().map(a->modelMapper.map(a,OrderDTO.class)).toList();

    }

    public OrderDTO getOrderById(Long orderId) {
        var order =ordersRespository.findById(orderId).orElseThrow(()->new RuntimeException("Order Not Found"));
        return modelMapper.map(order,OrderDTO.class);
    }
}
