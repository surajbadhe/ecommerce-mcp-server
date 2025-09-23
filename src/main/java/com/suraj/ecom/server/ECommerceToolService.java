package com.suraj.ecom.server;

import java.util.List;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient; // Changed import

import com.suraj.ecom.model.AddItemRequest;
import com.suraj.ecom.model.BasketResponse;
import com.suraj.ecom.model.BrandResponse;
import com.suraj.ecom.model.OrderDto;
import com.suraj.ecom.model.OrderResponse;
import com.suraj.ecom.model.ProductResponse;
import com.suraj.ecom.model.ShippingAddress;
import com.suraj.ecom.model.TypeResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ECommerceToolService {
	
    private final RestClient restClient;

    // --- Product Tools ---

    @Tool(name = "getProducts", description = "Get a list of available products. You can optionally filter by brand or type ID.")
    public List<ProductResponse> getProducts(Long brandId, Long typeId) {
        var response = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/products")
                        .queryParamIfPresent("brandId", java.util.Optional.ofNullable(brandId))
                        .queryParamIfPresent("typeId", java.util.Optional.ofNullable(typeId))
                        .build())
                .retrieve()
                .body(new ParameterizedTypeReference<RestPage<ProductResponse>>() {});
        return response != null ? response.getContent() : List.of();
    }

    @Tool(name = "getProductById", description = "Get the details of a single product by its unique ID.")
    public ProductResponse getProductById(Long productId) {
        return restClient.get()
                .uri("/api/products/{id}", productId)
                .retrieve()
                .body(ProductResponse.class);
    }

    // --- Brand and Type Tools ---

    @Tool(name = "getBrands", description = "Get a list of all available product brands.")
    public List<BrandResponse> getBrands() {
        return restClient.get()
                .uri("/api/products/brands")
                .retrieve()
                .body(new ParameterizedTypeReference<List<BrandResponse>>() {});
    }

    @Tool(name = "getTypes", description = "Get a list of all available product types.")
    public List<TypeResponse> getTypes() {
        return restClient.get()
                .uri("/api/products/types")
                .retrieve()
                .body(new ParameterizedTypeReference<List<TypeResponse>>() {});
    }

    // --- Basket Tools ---

    @Tool(name = "getUserBasket", description = "Gets the current shopping basket for a user. The user is identified by a unique identifier.")
    public BasketResponse getUserBasket(String userIdentifier) {
        // NOTE: In a real app, the userIdentifier would be retrieved from the security context, not passed as a parameter.
        // For now, we'll hardcode it in the controller, so the LLM doesn't need to know it.
        return restClient.get()
                .uri("/api/basket")
                .retrieve()
                .body(BasketResponse.class);
    }

    @Tool(name = "addItemToBasket", description = "Adds a product to the user's shopping basket or updates its quantity.")
    public BasketResponse addItemToBasket(Long productId, int quantity) {
        AddItemRequest requestBody = new AddItemRequest(productId, quantity);
        return restClient.post()
                .uri("/api/basket/items")
                .body(requestBody)
                .retrieve()
                .body(BasketResponse.class);
    }

    @Tool(name = "removeItemFromBasket", description = "Removes a product completely from the user's shopping basket.")
    public BasketResponse removeItemFromBasket(Long productId) {
        return restClient.delete()
                .uri("/api/basket/items/{productId}", productId)
                .retrieve()
                .body(BasketResponse.class);
    }

    // --- Order Tools ---

    @Tool(name = "createOrder", description = "Creates a new order from a user's basket. Requires the basket ID and shipping address.")
    public Long createOrder(Long basketId, ShippingAddress shippingAddress) {
        OrderDto orderDto = new OrderDto(basketId, 500L, shippingAddress); // Assuming a fixed 500 cent delivery fee
        return restClient.post()
                .uri("/api/orders")
                .body(orderDto)
                .retrieve()
                .body(Long.class);
    }

    @Tool(name = "getOrderById", description = "Get the details of a specific order by its unique ID.")
    public OrderResponse getOrderById(Long orderId) {
        return restClient.get()
                .uri("/api/orders/{orderId}", orderId)
                .retrieve()
                .body(OrderResponse.class);
    }
    
    // Helper class for deserializing Spring's Page object
    static class RestPage<T> {
        private List<T> content;
        public List<T> getContent() { return content; }
        public void setContent(List<T> content) { this.content = content; }
    }
}