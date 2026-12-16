package com.ecommerce.APIGateWayService.filters;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.OrderedGatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.cloud.gateway.filter.factory.GatewayFilterFactory;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
@Slf4j
public class CustomGateWayFilter extends AbstractGatewayFilterFactory<CustomGateWayFilter.Config>  {




    //step1 create a static config inner class
    @Data
    public static class Config{
        private boolean enabled;
    }
    //step2 create a constructor
    public CustomGateWayFilter( ) {
        super(Config.class);
    }
    //step3 override the apply method
    @Override
    public GatewayFilter apply(Config config) {

        return  new OrderedGatewayFilter((exchange, chain) -> {
            //@Override
            //public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain){

                if(!config.enabled) {return  chain.filter(exchange);}

                 log.info("enter CustomGateWayFilter");
                return chain.filter(exchange).then(Mono.fromRunnable(()->{
                    log.info("exited CustomGateWayFilter");
                }));
            },4);

    }


}
