package com.vks.agp.registrar;

import com.vks.agp.entity.ApiGateway;
import com.vks.agp.service.ApiGatewayService;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.client.DefaultServiceInstance;
import org.springframework.cloud.client.discovery.simple.reactive.SimpleReactiveDiscoveryProperties;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ApiGatewayInstanceRegistrar {

	private final ApiGatewayService apiGatewayService;
	private final SimpleReactiveDiscoveryProperties simpleReactiveDiscoveryProperties;

	public Mono<Void> registerInstances() {
		return apiGatewayService.findApiGateways().collectList().flatMap(this::updateDiscoveryProperties);
	}

	private Mono<Void> updateDiscoveryProperties(List<ApiGateway> apiGateways) {
		Map<String, List<DefaultServiceInstance>> map = apiGateways.stream().collect(Collectors.groupingBy(
				ApiGateway::getServiceName, Collectors.mapping(this::toServiceInstance, Collectors.toList())));
		simpleReactiveDiscoveryProperties.setInstances(map);
		return Mono.empty();
	}

	private DefaultServiceInstance toServiceInstance(ApiGateway apiGateway) {
		URI uri = URI.create(apiGateway.getUri());
		String host = uri.getScheme();
		boolean secure = "https".equalsIgnoreCase(uri.getScheme());
		int port = uri.getPort() != -1 ? uri.getPort() : (secure ? 443 : 80);
		return new DefaultServiceInstance(apiGateway.getServiceName() + "-" + port, apiGateway.getServiceName(), host,
				port, secure);
	}

}
