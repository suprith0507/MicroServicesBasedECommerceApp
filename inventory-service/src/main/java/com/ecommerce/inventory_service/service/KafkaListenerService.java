package com.ecommerce.inventory_service.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaListenerService {

    @KafkaListener(topics="orders")
    public void listenOrders1(String message) {   //consumer1 from the group1
        System.out.println("listenOrders1 "+message);
    }
    @KafkaListener(topics="orders")
    public void listenOrders2(String message) {//consumer2 from the group1
        System.out.println("listenOrders2 "+message);
    }
    @KafkaListener(topics="orders")
    public void listenOrders3(String message) { //consumer3 from the group1
        System.out.println("listenOrders2 "+message);
    }
}
