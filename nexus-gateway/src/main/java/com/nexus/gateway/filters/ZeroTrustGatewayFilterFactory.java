package com.nexus.gateway.filters;

import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class ZeroTrustGatewayFilterFactory extends AbstractGatewayFilterFactory<ZeroTrustGatewayFilterFactory.Config> {

    public ZeroTrustGatewayFilterFactory() {
        super(Config.class);
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            // Check for our custom Zero-Trust Header
            String token = exchange.getRequest().getHeaders().getFirst("X-Nexus-Trust-Token");

            if (token == null || token.isEmpty()) {
                return onError(exchange, "Zero-Trust Error: No Trust Token Found", HttpStatus.UNAUTHORIZED);
            }

            // Simple validation logic
            if (token.contains("BIO_SIG_") || token.startsWith("TmV4dXM=")) {
                return chain.filter(exchange);
            }

            return onError(exchange, "Zero-Trust Error: Invalid or Expired Token", HttpStatus.FORBIDDEN);
        };
    }

    private Mono<Void> onError(ServerWebExchange exchange, String err, HttpStatus status) {
        exchange.getResponse().setStatusCode(status);
        return exchange.getResponse().setComplete();
    }

    public static class Config {
        // You can add configuration properties here if needed
    }
}