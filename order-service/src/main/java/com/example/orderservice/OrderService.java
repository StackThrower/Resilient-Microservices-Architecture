package com.example.orderservice;

import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class OrderService {

    private final WebClient.Builder webClientBuilder;

    public OrderService(WebClient.Builder webClientBuilder) {
        this.webClientBuilder = webClientBuilder;
    }

    @CircuitBreaker(name = "inventory", fallbackMethod = "fallbackInventory")
    @Retry(name = "inventory")
    @Bulkhead(name = "inventory")
    public InventoryResponse callInventory() {
        return webClientBuilder.build()
                .get()
                .uri("http://inventory-service/api/inventory")
                .retrieve()
                .bodyToMono(InventoryResponse.class)
                .block();
    }

    public InventoryResponse fallbackInventory(Throwable t) {
        return new InventoryResponse("cached-data", true);
    }
}

