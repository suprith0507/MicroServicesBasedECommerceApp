package com.ecommerce.APIGateWayService.filters;

import com.ecommerce.APIGateWayService.services.JWTService;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.OrderedGatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
@Slf4j
public class AuthorizationGatewayFilterFactory extends AbstractGatewayFilterFactory<AuthorizationGatewayFilterFactory.Config> {

    private final JWTService jwtService;

    //step1 define a static config inner class
    @Data
    public static class Config{
        private boolean enabled;
        private List<String> allowedRoles;

    }

    //step2 define a default constructor with no args
    public AuthorizationGatewayFilterFactory(JWTService jwtService) {
        super(Config.class);
        this.jwtService=jwtService;
    }

    //step3 implement the apply method
    @Override
    public GatewayFilter apply(Config config) {

        return new OrderedGatewayFilter((exchange, chain) -> {
            log.info("entered into AuthorizationGateWayFilterFactory");
            if(!config.enabled) { return chain.filter(exchange);}
            try {
                String authorizationHeader = exchange.getRequest().getHeaders().getFirst("Authorization");
                if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
                    exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                    return exchange.getResponse().setComplete();
                }
                String token = authorizationHeader.substring(7);

                List<String> roles = jwtService.extractRolesFromToken(token);

                List<String> allowedRoles = config.allowedRoles;
                boolean roleMatched = roles.stream()
                        .anyMatch(allowedRoles::contains);

                if (!roleMatched) {
                    exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);
                    return exchange.getResponse().setComplete();

                }

                return chain.filter(exchange).then(Mono.fromRunnable(
                        new Runnable() {
                            public void run() {
                                System.out.println("exiting AuthorizationGateWayFilterFactory");
                            }
                        }
                        )
                );
            }
            catch (Exception e) {
                System.out.println(e.getMessage());
                exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);
                return exchange.getResponse().setComplete();
            }
        },6);
    }

}
