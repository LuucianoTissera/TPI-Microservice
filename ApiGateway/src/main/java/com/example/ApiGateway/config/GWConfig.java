package com.example.ApiGateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GWConfig {

    @Bean
    public RouteLocator configurarRutas(RouteLocatorBuilder builder){
        return builder.routes()
            // Rutas del microservicio Camiones
            .route("camiones-route", p -> p
                .path("/camiones/**")                     
                .uri("http://camiones:8080")     
            )
            
            // Rutas del microservicio Clientes
            .route("clientes-route", p -> p
                .path("/clientes/**")                     
                .uri("http://clientes:8081")     
            )
            
            .build();
    }
}
