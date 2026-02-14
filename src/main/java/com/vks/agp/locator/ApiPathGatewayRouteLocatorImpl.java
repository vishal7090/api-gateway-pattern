package com.vks.agp.locator;

import org.springframework.cloud.gateway.route.Route;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.BooleanSpec;
import org.springframework.cloud.gateway.route.builder.Buildable;
import org.springframework.cloud.gateway.route.builder.PredicateSpec;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import com.vks.agp.entity.ApiRoute;
import com.vks.agp.registrar.ApiPathGatewayInstanceRegistrar;
import com.vks.agp.service.ApiRouteService;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;

@RequiredArgsConstructor
public class ApiPathGatewayRouteLocatorImpl implements RouteLocator {

	private final ApiRouteService apiRouteService;
	private final ApiPathGatewayInstanceRegistrar apiPathGatewayInstanceRegistrar;
	private final RouteLocatorBuilder routeLocatorBuilder;

	@Override
	public Flux<Route> getRoutes() {
		RouteLocatorBuilder.Builder routesBuilder = routeLocatorBuilder.routes();
		return apiPathGatewayInstanceRegistrar.registerInstances()
				.thenMany(apiRouteService.findApiRoutes()
						.map(apiRoute -> routesBuilder.route(String.valueOf(apiRoute.getId()),
								predicateSpec -> setPredicateSpec(apiRoute, predicateSpec)))
						.collectList().flatMapMany(ignored -> routesBuilder.build().getRoutes()));
	}

	private Buildable<Route> setPredicateSpec(ApiRoute apiRoute, PredicateSpec predicateSpec) {
		BooleanSpec booleanSpec = predicateSpec.path(apiRoute.getPath());
		if (StringUtils.hasText(apiRoute.getMethod())) {
			booleanSpec.and().method(apiRoute.getMethod());
		}
		return booleanSpec.uri(resolveUri(apiRoute.getUri()));
	}

	private String resolveUri(String uri) {
		if (ObjectUtils.isEmpty(uri)) {
			throw new IllegalArgumentException("API Route URI cannot be empty");
		}
		if (uri.toLowerCase().startsWith("http")) {
			return uri;
		}
		return "lb://" + uri;
	}
}