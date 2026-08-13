package com.bootcamp18.gatewayservice.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration // Menandakan class ini berisi konfigurasi bean spring
public class GatewayConfig {
    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder){
        return builder.routes()
                .route("userservice", r -> r
                        .path("/gateway/user/**")
                        .filters(f -> {
                            f.rewritePath(
                                    "/gateway/user/(?<segment>.*)",
                                    "/user/${segment}"
                            );
                            return f;
                        })
                        .uri("lb://userservice")
                )
                .route("pokemon-service", r -> r
                        .path("/gateway/pokemon/**")
                        .filters(f -> {
                            f.rewritePath(
                                    "/gateway/pokemon/(?<segment>.*)",
                                    "/pokemon/${segment}"
                            );
                            return f;
                        })
                        .uri("lb://pokemon-service")
                )
                .route("tradeservice", r -> r
                        .path("/gateway/trade/**")
                        .filters(f -> {
                            f.rewritePath(
                                    "/gateway/trade/(?<segment>.*)",
                                    "/trade/${segment}"
                            );
                            return f;
                        })
                        .uri("lb://tradeservice")
                )
                .build();
    }
}
