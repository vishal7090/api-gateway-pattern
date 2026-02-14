package com.vks.agp.service.impl;

import com.vks.agp.entity.ApiRoute;
import com.vks.agp.model.ApiRouteSaveRequest;
import com.vks.agp.repository.ApiRouteRepository;
import com.vks.agp.service.ApiRouteService;
import com.vks.agp.service.GatewayRouteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ApiRouteServiceImpl implements ApiRouteService {

    private final ApiRouteRepository apiRouteRepository;

    private GatewayRouteService gatewayRouteService;

    @Override
    public Flux<ApiRoute> findApiRoutes() {
        return apiRouteRepository.findAll();
    }

    @Override
    public Mono<ApiRoute> findApiRoute(Long id) {
        return findAndValidateApiRoute(id);
    }

    @Override
    public Mono<Void> createApiRoute(ApiRouteSaveRequest apiRouteSaveRequest) {
        ApiRoute apiRoute = setNewApiRoute(new ApiRoute(), apiRouteSaveRequest);
        return apiRouteRepository.save(apiRoute)
                .doOnSuccess(obj -> gatewayRouteService.refresh())
                .then();
    }

    @Override
    public Mono<Void> updateApiRoute(Long id,
                                     ApiRouteSaveRequest apiRouteSaveRequest) {
        return findAndValidateApiRoute(id)
                .map(apiRoute -> setNewApiRoute(apiRoute, apiRouteSaveRequest))
                .flatMap(apiRouteRepository::save)
                .doOnSuccess(obj -> gatewayRouteService.refresh())
                .then();
    }

    @Override
    public Mono<Void> deleteApiRoute(Long id) {
        return findAndValidateApiRoute(id)
                .flatMap(apiRoute -> apiRouteRepository.deleteById(apiRoute.getId()))
                .doOnSuccess(obj -> gatewayRouteService.refresh());
    }

    private Mono<ApiRoute> findAndValidateApiRoute(Long id) {
        return apiRouteRepository.findById(id)
                .switchIfEmpty(Mono.error(
                        new RuntimeException(String.format("Api route with id %d not found", id))));
    }

    private ApiRoute setNewApiRoute(ApiRoute apiRoute,
                                    ApiRouteSaveRequest createOrUpdateApiRouteRequest) {
        apiRoute.setPath(createOrUpdateApiRouteRequest.getPath());
        apiRoute.setMethod(createOrUpdateApiRouteRequest.getMethod());
        apiRoute.setUri(createOrUpdateApiRouteRequest.getUri());
        return apiRoute;
    }

}
