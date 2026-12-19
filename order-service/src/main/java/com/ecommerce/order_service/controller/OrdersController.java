package com.ecommerce.order_service.controller;


import com.ecommerce.order_service.dto.OrderDTO;
import com.ecommerce.order_service.entity.Orders;
import com.ecommerce.order_service.service.OrdersService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/core")
@RequiredArgsConstructor
@Slf4j
public class OrdersController {

    private final OrdersService ordersService;
    private final KafkaTemplate<String, String> kafkaTemplate;

    @GetMapping("/postMessage/{message}")
    public String postMessage( @PathVariable String message) {
        for(int i=0; i<10; i++) {
            kafkaTemplate.send("orders",""+i%2,message);
        }
        return "Message posted to Kafka";

    }

    @GetMapping("/allOrders" )
    public ResponseEntity<List<OrderDTO>> findAllOrders(@RequestHeader HttpHeaders headers){
        log.info("Incoming traceparent: {}",
                headers.getFirst("traceparent"));

        log.info("Incoming B3 trace ID: {}",
                headers.getFirst("X-B3-TraceId"));
        log.info("W3C traceparent: {}",
                headers.getFirst("traceparent"));

        log.info("B3 single header: {}",
                headers.getFirst("b3"));

        log.info("B3 multi TraceId: {}",
                headers.getFirst("X-B3-TraceId"));

        log.info("B3 multi SpanId: {}",
                headers.getFirst("X-B3-SpanId"));
        ordersService.getAllOrders();
        return ResponseEntity.ok().body(ordersService.getAllOrders());
    }
    @GetMapping("/{orderId}")
    public ResponseEntity<OrderDTO> findOrderById(@PathVariable("orderId") Long orderId){
        return ResponseEntity.ok().body(ordersService.getOrderById(orderId));
    }
}
