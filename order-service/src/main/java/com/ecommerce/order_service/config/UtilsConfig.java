package com.ecommerce.order_service.config;

import com.netflix.discovery.DiscoveryClient;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;


@Configuration
public class UtilsConfig {

    @Bean

    public ModelMapper modelMapper() {
        return new ModelMapper();
    }

    @Bean
    public RestClient restClient() {
        return RestClient.create();
    }

  /*  @Bean
    public DiscoveryClient discoveryClient() {
        return new DiscoveryClient();
    }*--not required

    /*Application Startup
        │
        ▼
Eureka Client Auto Configuration
        │
        ▼
Create DiscoveryClient Bean
        │
        ▼
Register Bean In IOC Container

So you can directly inject it:no need to create bean from configuration class .
   */


}
