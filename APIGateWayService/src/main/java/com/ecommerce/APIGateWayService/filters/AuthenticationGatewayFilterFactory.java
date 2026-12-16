package com.ecommerce.APIGateWayService.filters;

import com.ecommerce.APIGateWayService.services.JWTService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.OrderedGatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;

import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
@Slf4j
public class AuthenticationGatewayFilterFactory extends AbstractGatewayFilterFactory<AuthenticationGatewayFilterFactory.Config>  {

    private final JWTService jwtService;


    //step1 create a static inner class called config
    @Data
    public static class Config {
     private boolean enabled;
    }


    //step2 add a default constructor
    public AuthenticationGatewayFilterFactory(JWTService jwtService) {
        super(Config.class);
        this.jwtService = jwtService;
    }

    //step3 implement apply method
    @Override
    public GatewayFilter apply(Config config) {



        return new OrderedGatewayFilter((exchange, chain) ->  {
           // @Override
            //public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

            log.info("AuthenticationGatewayFilterFactory entered");
                if (!config.enabled) {
                    return chain.filter(exchange);
                }
                try {
                    String authorizationHeader = exchange.getRequest().getHeaders().getFirst("Authorization");
                    if (authorizationHeader == null ||
                            !authorizationHeader.startsWith("Bearer ")) {

                        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                        return exchange.getResponse().setComplete();
                    }
                    String token = authorizationHeader.substring(7);
                    String userId = jwtService.extractUsernameFromToken(token);

                    if (userId == null || userId.isBlank()) {
                        exchange.getResponse()
                                .setStatusCode(HttpStatus.UNAUTHORIZED);

                        return exchange.getResponse().setComplete();
                    }

                    ServerWebExchange modifiedExchange = exchange.mutate().request(a -> a.headers(b -> b.set("X-UserId", userId))).build();

                    ResponseCookie cookie = ResponseCookie
                            .from("responseHeader", "suprith")
                            .httpOnly(true)
                            .secure(true)
                            .path("/")
                            .build();
                    modifiedExchange.getResponse().beforeCommit(() -> {
                        modifiedExchange.getResponse().addCookie(cookie);
                        return Mono.empty();
                    });

                    System.out.println("Response intercepted: Cookie added");

                    return chain.filter(modifiedExchange).then(Mono.fromRunnable(
                            new Runnable() {
                                @Override
                                public void run() {

                                    log.info("Tata bye bye go safe to your destination!! printing this after commiting the response with the newly added token and commiting it back");
                                }
                            }
                    ));
                }
                catch (Exception e) {
                    log.info(e.getMessage());

                    exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                    return exchange.getResponse().setComplete();
                }
            },5);



}




}