package com.ecommerce.APIGateWayService.filters;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
@Slf4j
public class GlobalLoggingFilter implements GlobalFilter, Ordered {
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        //prefilter
        log.info("The request when entered into GlobalLoggingFilter {}",exchange.getRequest().getPath());

        //postfilter
        return chain.filter(exchange).then(Mono.fromRunnable(
                new Runnable() {
                    @Override
                    public void run() {
                        log.info("The response when returning back into GlobalLoggingFilter {}",exchange.getResponse().getStatusCode());
                    }
                }
        ));
    }

    @Override
    public int getOrder() {
        return 3;
    }
}
