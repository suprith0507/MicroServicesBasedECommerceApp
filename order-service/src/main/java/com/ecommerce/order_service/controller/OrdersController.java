package com.ecommerce.order_service.controller;


import com.ecommerce.order_service.dto.OrderDTO;
import com.ecommerce.order_service.entity.Orders;
import com.ecommerce.order_service.service.OrdersService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrdersController {

    private final OrdersService ordersService;

    @GetMapping("/allOrders")
    public ResponseEntity<List<OrderDTO>> findAllOrders(){
        ordersService.getAllOrders();
        return ResponseEntity.ok().body(ordersService.getAllOrders());
    }
    @GetMapping("/{orderId}")
    public ResponseEntity<OrderDTO> findOrderById(@PathVariable("orderId") Long orderId){
        return ResponseEntity.ok().body(ordersService.getOrderById(orderId));
    }
}
