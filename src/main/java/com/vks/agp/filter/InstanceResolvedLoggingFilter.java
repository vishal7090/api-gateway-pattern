package com.vks.agp.filter;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.cloud.gateway.support.ServerWebExchangeUtils;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
@Slf4j
public class InstanceResolvedLoggingFilter implements GlobalFilter, Ordered {

	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
		return chain.filter(exchange).doOnSubscribe(subscription -> {
			String originalScheme = exchange.getAttributeOrDefault("loadBalanced", false).toString();
			String resolvedUri = exchange.getAttribute(ServerWebExchangeUtils.GATEWAY_ROUTE_ATTR) != null
					? exchange.getAttribute(ServerWebExchangeUtils.GATEWAY_ROUTE_ATTR).toString()
					: "unknown";
			log.info("After LB-Scheme {} | Target: {}", originalScheme, resolvedUri);
		});
	}

	@Override
	public int getOrder() {
		return 10101;
	}
}
