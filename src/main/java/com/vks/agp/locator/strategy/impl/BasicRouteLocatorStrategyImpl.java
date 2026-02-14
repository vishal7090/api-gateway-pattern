package com.vks.agp.locator.strategy.impl;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.stereotype.Component;

import com.vks.agp.locator.ApiPathRouteLocatorImpl;
import com.vks.agp.locator.enumeration.RouteLocatorType;
import com.vks.agp.locator.strategy.RouteLocatorStrategy;
import com.vks.agp.service.ApiRouteService;

@Component
public class BasicRouteLocatorStrategyImpl implements RouteLocatorStrategy {

	private final ApiRouteService apiRouteService;
	private final RouteLocatorBuilder routeLocatorBuilder;

	public BasicRouteLocatorStrategyImpl(ApiRouteService apiRouteService, RouteLocatorBuilder routeLocatorBuilder) {
		this.apiRouteService = apiRouteService;
		this.routeLocatorBuilder = routeLocatorBuilder;
	}

	@Override
	public RouteLocatorType getType() {
		return RouteLocatorType.BASIC;
	}

	@Override
	public RouteLocator buildRouteLocator() {
		return new ApiPathRouteLocatorImpl(apiRouteService, routeLocatorBuilder);
	}
}
