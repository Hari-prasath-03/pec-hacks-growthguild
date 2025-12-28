package tech.hariprasath.apigateway.config;

import lombok.RequiredArgsConstructor;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class RouteConfig {

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("auth-service", r -> r.path("/user/**")
                        .uri("http://auth-service:8082")
                )
                .route("product-service", r -> r.path("/product/**")
                        .uri("http://product-service:8084")
                )
                .route("ai-assist-service", r -> r.path("/ai/**")
                        .uri("http://ai-assist-service:8086")
                )
                .build();
    }
}
