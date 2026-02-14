package com.vks.agp.service;

import com.vks.agp.entity.ApiLimiter;
import com.vks.agp.model.ApiLimiterSaveRequest;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ApiLimiterService {

	Flux<ApiLimiter> findApiLimiters();

	Mono<ApiLimiter> findApiLimiter(Long id);

	Mono<Void> createApiLimiter(ApiLimiterSaveRequest apiLimiterSaveRequest);

	Mono<Void> updateApiLimiter(Long id, ApiLimiterSaveRequest apiLimiterSaveRequest);

	Mono<Void> deleteApiLimiter(Long id);

	Mono<ApiLimiter> findMatchesApiLimiter(String path, String method);
}
