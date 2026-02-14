package com.vks.agp.locator.strategy;

import com.vks.agp.locator.enumeration.RouteLocatorType;
import org.springframework.cloud.gateway.route.RouteLocator;

public interface RouteLocatorStrategy {

	RouteLocatorType getType();

	RouteLocator buildRouteLocator();
}
