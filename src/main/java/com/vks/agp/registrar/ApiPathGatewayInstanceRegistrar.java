package com.vks.agp.registrar;

import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.vks.agp.entity.ApiRoute;
import com.vks.agp.service.ApiRouteService;
import org.springframework.cloud.client.DefaultServiceInstance;
import org.springframework.cloud.client.discovery.simple.reactive.SimpleReactiveDiscoveryProperties;
import org.springframework.stereotype.Component;

import com.vks.agp.entity.ApiGateway;
import com.vks.agp.service.ApiGatewayService;

import lombok.RequiredArgsConstructor;
import org.springframework.util.StringUtils;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class ApiPathGatewayInstanceRegistrar {

	private final ApiGatewayService apiGatewayService;
	private final ApiRouteService apiRouteService;
	private final SimpleReactiveDiscoveryProperties simpleReactiveDiscoveryProperties;

	public Mono<Void> registerInstances() {
		return apiGatewayService.findApiGateways().collectList().flatMap(apiGateways -> {
			if (!apiGateways.isEmpty()) {
				Map<String, List<DefaultServiceInstance>> map = apiGateways.stream().collect(Collectors.groupingBy(
						ApiGateway::getServiceName, Collectors.mapping(this::toServiceInstance, Collectors.toList())));
				simpleReactiveDiscoveryProperties.setInstances(map);
				return Mono.empty();
			} else {
				return apiRouteService.findApiRoutes().collectList().flatMap(apiRoutes -> {
					Map<String, List<DefaultServiceInstance>> grouped = apiRoutes.stream()
							.filter(route -> StringUtils.hasText(route.getUri()))
							.collect(Collectors.groupingBy(route -> {
								if (StringUtils.hasText(route.getPath())) {
									return route.getPath();
								}
								try {
									return URI.create(route.getUri()).getHost();
								} catch (Exception e) {
									return "unknown";
								}
							}, Collectors.mapping(this::toServiceInstance, Collectors.toList())));

					simpleReactiveDiscoveryProperties.setInstances(grouped);
					return Mono.empty();
				});
			}
		});
	}

	private DefaultServiceInstance toServiceInstance(ApiRoute apiRoute) {
		URI uri = URI.create(apiRoute.getUri());
		String host = uri.getHost();
		boolean secure = "https".equalsIgnoreCase(uri.getScheme());
		int port = uri.getPort() != -1 ? uri.getPort() : (secure ? 443 : 80);
		return new DefaultServiceInstance(apiRoute.getPath() + "-" + port, apiRoute.getPath(), host, port, secure);
	}

	private DefaultServiceInstance toServiceInstance(ApiGateway apiGateway) {
		URI uri = URI.create(apiGateway.getUri());
		String host = uri.getHost();
		boolean secure = "https".equalsIgnoreCase(uri.getScheme());
		int port = uri.getPort() != -1 ? uri.getPort() : (secure ? 443 : 80);
		return new DefaultServiceInstance(apiGateway.getServiceName() + "-" + port, apiGateway.getServiceName(), host,
				port, secure);
	}

}
