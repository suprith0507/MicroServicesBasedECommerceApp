package com.ecommerce.inventory_service.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaConfig {

    @Bean   //to return a new topic everytime during the startup
    public NewTopic ordersTopic() {
        return new NewTopic("orders1", 1, (short) 1);
    }
}
