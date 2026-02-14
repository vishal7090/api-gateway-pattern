package com.vks.agp.configuration;

import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.vks.agp.locator.strategy.factory.RouteLocatorStrategyFactory;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class GatewayConfiguration {

	@Bean
	@RefreshScope
	public RouteLocator routeLocator(RouteLocatorStrategyFactory routeLocatorStrategyFactory) {
		return routeLocatorStrategyFactory.getRouteLocator();
	}

}
