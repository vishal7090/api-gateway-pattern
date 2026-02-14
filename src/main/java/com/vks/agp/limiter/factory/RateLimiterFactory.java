package com.vks.agp.limiter.factory;

import com.vks.agp.limiter.enumeration.RateLimitType;
import com.vks.agp.limiter.service.RateLimiter;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class RateLimiterFactory {

	private final Map<RateLimitType, RateLimiter> rateLimiterMap;

	public RateLimiterFactory(List<RateLimiter> rateLimiters) {
		this.rateLimiterMap = rateLimiters.stream()
				.collect(Collectors.toMap(RateLimiter::getRateLimitType, Function.identity(), (rl1, rl2) -> rl1));
	}

	public RateLimiter getRateLimiter(RateLimitType rateLimitType) {
		return Optional.ofNullable(rateLimiterMap.get(rateLimitType))
				.orElseThrow(() -> new IllegalArgumentException("No RateLimiter fond for type : " + rateLimitType));
	}

}
