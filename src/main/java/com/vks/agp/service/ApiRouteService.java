package com.vks.agp.service;

import com.vks.agp.entity.ApiRoute;
import com.vks.agp.model.ApiRouteSaveRequest;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ApiRouteService {

	Flux<ApiRoute> findApiRoutes();

	Mono<ApiRoute> findApiRoute(Long id);

	Mono<Void> createApiRoute(ApiRouteSaveRequest apiRouteSaveRequest);

	Mono<Void> updateApiRoute(Long id, ApiRouteSaveRequest apiRouteSaveRequest);

	Mono<Void> deleteApiRoute(Long id);
}
