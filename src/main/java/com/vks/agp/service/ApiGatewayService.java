package com.vks.agp.service;

import com.vks.agp.entity.ApiGateway;
import com.vks.agp.model.ApiGatewaySaveRequest;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ApiGatewayService {

	Flux<ApiGateway> findApiGateways();

	Mono<ApiGateway> findApiGateway(Long id);

	Mono<Void> createApiGateway(ApiGatewaySaveRequest apiGatewaySaveRequest);

	Mono<Void> updateApiGateway(Long id, ApiGatewaySaveRequest apiGatewaySaveRequest);

	Mono<Void> deleteApiGateway(Long id);
}
