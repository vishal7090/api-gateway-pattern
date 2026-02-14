package com.vks.agp.locator.strategy.impl;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.stereotype.Component;

import com.vks.agp.locator.ApiPathGatewayRouteLocatorImpl;
import com.vks.agp.locator.enumeration.RouteLocatorType;
import com.vks.agp.locator.strategy.RouteLocatorStrategy;
import com.vks.agp.registrar.ApiPathGatewayInstanceRegistrar;
import com.vks.agp.service.ApiRouteService;

@Component
public class LimitRouteLocatorStrategyImpl implements RouteLocatorStrategy {

	private final ApiRouteService apiRouteService;
	private final ApiPathGatewayInstanceRegistrar apiPathGatewayInstanceRegistrar;
	private final RouteLocatorBuilder routeLocatorBuilder;

	public LimitRouteLocatorStrategyImpl(ApiRouteService apiRouteService,
										 ApiPathGatewayInstanceRegistrar apiPathGatewayInstanceRegistrar, RouteLocatorBuilder routeLocatorBuilder) {
		this.apiRouteService = apiRouteService;
		this.apiPathGatewayInstanceRegistrar = apiPathGatewayInstanceRegistrar;
		this.routeLocatorBuilder = routeLocatorBuilder;
	}

	@Override
	public RouteLocatorType getType() {
		return RouteLocatorType.LIMIT;
	}

	@Override
	public RouteLocator buildRouteLocator() {
		return new ApiPathGatewayRouteLocatorImpl(apiRouteService, apiPathGatewayInstanceRegistrar,
				routeLocatorBuilder);
	}
}
