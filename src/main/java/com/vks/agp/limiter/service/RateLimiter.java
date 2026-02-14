package com.vks.agp.limiter.service;

import com.vks.agp.entity.ApiLimiter;
import com.vks.agp.limiter.enumeration.RateLimitType;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

public interface RateLimiter {

	RateLimitType getRateLimitType();

	Mono<Boolean> applyRateLimit(ServerWebExchange exchange, ApiLimiter apiLimiter);
}
