package com.vks.agp.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import com.vks.agp.limiter.enumeration.RateLimitType;
import io.swagger.v3.oas.annotations.Hidden;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.EnumSet;

@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApiLimiterSaveRequest {

	@NotBlank
	private String uri;

	@NotBlank
	private String path;

	@NotBlank
	private String method;

	@NotBlank
	private String rateLimitType;

	private int globalReplenishRate;
	private int globalBurstCapacity;
	private int userReplenishRate;
	private int userBurstCapacity;
	private int ttl;
	private boolean active;
	private boolean excluded;

	@Hidden
	@AssertTrue
	private boolean isRateLimitTypeValid() {
		return EnumSet.allOf(RateLimitType.class).stream()
				.anyMatch(type -> type.name().equalsIgnoreCase(rateLimitType));
	}

	@Hidden
	@AssertTrue(message = "For Dual limit type, globalReplenishRate and userReplenishRate must be greater than 0, and burst capacities must be greater than or equal to replenish rates")
	private boolean isDualRateLimitValid() {
		if (!RateLimitType.DUAL.name().equalsIgnoreCase(rateLimitType)) {
			return true;
		}
		if (globalReplenishRate <= 0 || userReplenishRate <= 0) {
			return false;
		}

		if (globalBurstCapacity > 0 && globalBurstCapacity < globalReplenishRate) {
			return false;
		}
		return userBurstCapacity <= 0 || userBurstCapacity >= userReplenishRate;
	}

	@Hidden
	@AssertTrue(message = "For User limit type, userReplenishRate must be greater than 0, and burst capacities must be greater than or equal to replenish rates")
	private boolean isUserRateLimitValid() {
		if (!RateLimitType.USER.name().equalsIgnoreCase(rateLimitType)) {
			return true;
		}
		if (userReplenishRate <= 0) {
			return false;
		}

		return userBurstCapacity <= 0 || userBurstCapacity >= userReplenishRate;
	}

	@Hidden
	@AssertTrue(message = "For Global limit type, globalReplenishRate must be greater than 0, and burst capacities must be greater than or equal to replenish rates")
	private boolean isGlobalRateLimitValid() {
		if (!RateLimitType.GLOBAL.name().equalsIgnoreCase(rateLimitType)) {
			return true;
		}
		if (globalReplenishRate <= 0) {
			return false;
		}

		return globalBurstCapacity <= 0 || globalBurstCapacity >= globalReplenishRate;
	}
}
