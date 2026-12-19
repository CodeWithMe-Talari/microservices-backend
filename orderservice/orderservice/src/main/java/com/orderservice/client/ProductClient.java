package com.orderservice.client;

import com.orderservice.record.ProductResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

@Component
public class ProductClient {

    private final RestClient restClient;

    public ProductClient(RestClient productRestClient) {
        this.restClient = productRestClient;
    }

    @Retry(name = "productService")
    @CircuitBreaker( name = "productService" , fallbackMethod = "productServiceFallback")
    public ProductResponse getProduct(Long productId) {
        return restClient.get()
                .uri("/{id}", productId)
                .retrieve()
                .body(ProductResponse.class);
    }

    public ProductResponse productServiceFallback (Long productId,Throwable exception){

        throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,"Product service is currently unavailable. Please try agian later");
    }
}
