package com.vks.agp.limiter.service.impl;

import com.vks.agp.entity.ApiLimiter;
import com.vks.agp.limiter.enumeration.RateLimitType;
import com.vks.agp.limiter.service.RateLimiter;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Service
public class GlobalRateLimitImpl implements RateLimiter {
	@Override
	public RateLimitType getRateLimitType() {
		return RateLimitType.GLOBAL;
	}

	@Override
	public Mono<Boolean> applyRateLimit(ServerWebExchange exchange, ApiLimiter apiLimiter) {
		return null;
	}
}
