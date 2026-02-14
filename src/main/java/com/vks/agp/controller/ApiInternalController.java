package com.vks.agp.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.cloud.client.discovery.ReactiveDiscoveryClient;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/api/internal")
public class ApiInternalController {

	private final RouteLocator routeLocator;
	private final ReactiveDiscoveryClient reactiveDiscoveryClient;

	@GetMapping("/routes")
	public Flux<Map<String, Object>> findRoutes() {
		return routeLocator.getRoutes().map(route -> Map.of("id", route.getId(), "order", route.getOrder(),
				"predicates", route.getPredicate(), "filters", route.getFilters(), "metadata", route.getMetadata()));
	}

	@GetMapping("/gateway/routes")
	public Flux<Map<String, Object>> getRoutes() {
		return routeLocator.getRoutes().flatMap(route -> {
			String serviceId = extractId(route.getUri().toString());

			Mono<List<Map<String, Object>>> instancesMono = reactiveDiscoveryClient.getInstances(serviceId)
					.map(instance -> {
						Map<String, Object> map = new HashMap<>();
						map.put("host", instance.getHost());
						map.put("port", instance.getPort());
						map.put("uri", instance.getUri().toString());
						return map;
					}).collectList(); // no defaultIfEmpty needed

			return instancesMono.map(instances -> {
				Map<String, Object> routeMap = new HashMap<>();
				routeMap.put("id", route.getId());
				routeMap.put("uri", route.getUri().toString());
				routeMap.put("serviceId", serviceId);
				routeMap.put("predicates", route.getPredicate());
				routeMap.put("instances", instances);
				return routeMap;
			});
		});
	}

	private String extractId(String uri) {
		if (uri.toLowerCase().startsWith("lb://")) {
			return uri.substring("lb://".length());
		}
		if (uri.toLowerCase().startsWith("http://") || uri.toLowerCase().startsWith("https://")) {
			return uri.replace("http://", "").replace("https://", "").split("/")[0];
		}
		return uri;
	}

}
