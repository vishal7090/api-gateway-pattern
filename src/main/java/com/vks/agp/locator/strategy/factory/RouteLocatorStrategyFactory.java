package com.vks.agp.locator.strategy.factory;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.stereotype.Component;

import com.vks.agp.locator.strategy.RouteLocatorStrategy;
import com.vks.agp.properties.model.RouteLocatorProps;

@Component
public class RouteLocatorStrategyFactory {

	private final Map<String, RouteLocatorStrategy> strategies;
	private final String configuredType;

	public RouteLocatorStrategyFactory(List<RouteLocatorStrategy> strategyList, RouteLocatorProps routeLocatorProps) {
		this.strategies = strategyList.stream().collect(Collectors.toMap(s -> s.getType().name(), Function.identity()));
		this.configuredType = routeLocatorProps.getType();
	}

	public RouteLocator getRouteLocator() {
		RouteLocatorStrategy strategy = strategies.getOrDefault(configuredType, strategies.get("BASIC"));
		if (strategy == null) {
			throw new IllegalStateException("No RouteLocatorStrategy found for type: " + configuredType);
		}
		return strategy.buildRouteLocator();
	}

}
