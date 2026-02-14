package com.vks.agp.filter;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.cloud.gateway.route.Route;
import org.springframework.cloud.gateway.support.ServerWebExchangeUtils;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@Component
@Slf4j
public class LoadBalancerDetectionFilter implements GlobalFilter, Ordered {

	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
		Route route = exchange.getAttribute(ServerWebExchangeUtils.GATEWAY_ROUTE_ATTR);
		if (route != null && route.getUri() != null) {
			String scheme = route.getUri().getScheme();
			if ("lb".equalsIgnoreCase(scheme)) {
				log.info("This route uses loadbalancer: {}", route.toString());
			} else {
				log.info("This route uses scheme: {}", scheme);
			}
		}
		return chain.filter(exchange).doOnSuccess(v -> {
			Object instance = exchange.getAttribute(ServerWebExchangeUtils.GATEWAY_LOADBALANCER_RESPONSE_ATTR);
			if (instance != null) {
				System.out.println("LoadBalancer resolved instance: " + instance);
			}
		});
	}

	@Override
	public int getOrder() {
		return 10000;
	}
}
