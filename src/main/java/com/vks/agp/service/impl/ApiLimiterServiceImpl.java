package com.vks.agp.service.impl;

import org.springframework.stereotype.Service;

import com.vks.agp.entity.ApiLimiter;
import com.vks.agp.model.ApiLimiterSaveRequest;
import com.vks.agp.repository.ApiLimiterRepository;
import com.vks.agp.service.ApiLimiterService;
import com.vks.agp.service.GatewayRouteService;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ApiLimiterServiceImpl implements ApiLimiterService {

	private final ApiLimiterRepository apiLimiterRepository;
	private GatewayRouteService gatewayRouteService;

	@Override
	public Flux<ApiLimiter> findApiLimiters() {
		return apiLimiterRepository.findAll();
	}

	@Override
	public Mono<ApiLimiter> findApiLimiter(Long id) {
		return findAndValidateApiLimiter(id);
	}

	@Override
	public Mono<Void> createApiLimiter(ApiLimiterSaveRequest apiLimiterSaveRequest) {
		ApiLimiter apiLimiter = setNewApiLimiter(new ApiLimiter(), apiLimiterSaveRequest);
		return apiLimiterRepository.save(apiLimiter).doOnSuccess(obj -> gatewayRouteService.refresh()).then();
	}

	@Override
	public Mono<Void> updateApiLimiter(Long id, ApiLimiterSaveRequest apiLimiterSaveRequest) {
		return findAndValidateApiLimiter(id).map(apiLimiter -> setNewApiLimiter(apiLimiter, apiLimiterSaveRequest))
				.flatMap(apiLimiterRepository::save).doOnSuccess(obj -> gatewayRouteService.refresh()).then();
	}

	@Override
	public Mono<Void> deleteApiLimiter(Long id) {
		return findAndValidateApiLimiter(id).flatMap(apiLimiter -> apiLimiterRepository.deleteById(apiLimiter.getId()))
				.doOnSuccess(obj -> gatewayRouteService.refresh());
	}

	@Override
	public Mono<ApiLimiter> findMatchesApiLimiter(String path, String method) {
		return apiLimiterRepository.findByPathLikeAndMethod(path, method);
	}

	private Mono<ApiLimiter> findAndValidateApiLimiter(Long id) {
		return apiLimiterRepository.findById(id)
				.switchIfEmpty(Mono.error(new RuntimeException(String.format("Api Limiter with id %d not found", id))));
	}

	private ApiLimiter setNewApiLimiter(ApiLimiter apiLimiter, ApiLimiterSaveRequest apiLimiterSaveRequest) {
		apiLimiter.setPath(apiLimiterSaveRequest.getPath());
		apiLimiter.setUri(apiLimiterSaveRequest.getUri());
		apiLimiter.setMethod(apiLimiterSaveRequest.getMethod());
		apiLimiter.setRateLimitType(apiLimiterSaveRequest.getRateLimitType());
		apiLimiter.setGlobalBurstCapacity(apiLimiterSaveRequest.getGlobalBurstCapacity());
		apiLimiter.setGlobalReplenishRate(apiLimiterSaveRequest.getGlobalReplenishRate());
		apiLimiter.setUserBurstCapacity(apiLimiterSaveRequest.getUserBurstCapacity());
		apiLimiter.setUserReplenishRate(apiLimiterSaveRequest.getUserReplenishRate());
		apiLimiter.setTtl(apiLimiterSaveRequest.getTtl());
		apiLimiter.setActive(apiLimiterSaveRequest.isActive());
		apiLimiter.setExcluded(apiLimiterSaveRequest.isExcluded());
		return apiLimiter;
	}

}
