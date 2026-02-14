package com.vks.agp.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;

import com.vks.agp.entity.ApiLimiter;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ApiLimiterRepository extends ReactiveCrudRepository<ApiLimiter, Long> {

	Mono<ApiLimiter> findByPathLikeAndMethod(String path, String method);

	Flux<ApiLimiter> findByUri(String uri);

}
