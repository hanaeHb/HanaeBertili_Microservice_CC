package com.example.gatewayservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.ReactiveDiscoveryClient;
import org.springframework.cloud.gateway.discovery.DiscoveryClientRouteDefinitionLocator;
import org.springframework.cloud.gateway.discovery.DiscoveryLocatorProperties;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GateWayServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(GateWayServiceApplication.class, args);
    }

    @Bean
    DiscoveryClientRouteDefinitionLocator routeLocator
            (ReactiveDiscoveryClient reactiveDiscoveryClient, DiscoveryLocatorProperties properties){
        return  new DiscoveryClientRouteDefinitionLocator(reactiveDiscoveryClient, properties);
    }
}
