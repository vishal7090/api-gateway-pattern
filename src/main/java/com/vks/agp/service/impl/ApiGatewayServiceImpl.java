package com.vks.agp.service.impl;

import org.springframework.stereotype.Service;

import com.vks.agp.entity.ApiGateway;
import com.vks.agp.model.ApiGatewaySaveRequest;
import com.vks.agp.repository.ApiGatewayRepository;
import com.vks.agp.service.ApiGatewayService;
import com.vks.agp.service.GatewayRouteService;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ApiGatewayServiceImpl implements ApiGatewayService {

	private final ApiGatewayRepository apiGatewayRepository;
	private GatewayRouteService gatewayGatewayService;

	@Override
	public Flux<ApiGateway> findApiGateways() {
		return apiGatewayRepository.findAll();
	}

	@Override
	public Mono<ApiGateway> findApiGateway(Long id) {
		return findAndValidateApiGateway(id);
	}

	@Override
	public Mono<Void> createApiGateway(ApiGatewaySaveRequest apiGatewaySaveRequest) {
		ApiGateway apiGateway = setNewApiGateway(new ApiGateway(), apiGatewaySaveRequest);
		return apiGatewayRepository.save(apiGateway).doOnSuccess(obj -> gatewayGatewayService.refresh()).then();
	}

	@Override
	public Mono<Void> updateApiGateway(Long id, ApiGatewaySaveRequest apiGatewaySaveRequest) {
		return findAndValidateApiGateway(id).map(apiGateway -> setNewApiGateway(apiGateway, apiGatewaySaveRequest))
				.flatMap(apiGatewayRepository::save).doOnSuccess(obj -> gatewayGatewayService.refresh()).then();
	}

	@Override
	public Mono<Void> deleteApiGateway(Long id) {
		return findAndValidateApiGateway(id).flatMap(apiGateway -> apiGatewayRepository.deleteById(apiGateway.getId()))
				.doOnSuccess(obj -> gatewayGatewayService.refresh());
	}

	private Mono<ApiGateway> findAndValidateApiGateway(Long id) {
		return apiGatewayRepository.findById(id)
				.switchIfEmpty(Mono.error(new RuntimeException(String.format("Api Gateway with id %d not found", id))));
	}

	private ApiGateway setNewApiGateway(ApiGateway apiGateway, ApiGatewaySaveRequest apiGatewaySaveRequest) {
		apiGateway.setServiceName(apiGatewaySaveRequest.getServiceName());
		apiGateway.setUri(apiGatewaySaveRequest.getUri());
		return apiGateway;
	}

}
