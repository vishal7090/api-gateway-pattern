package com.vks.agp.model;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class ApiLimiterResponse {

	private Long id;

	private String uri;
	private String path;
	private String method;
	private String rateLimitType;
	private int globalReplenishRate;
	private int globalBurstCapacity;
	private int userReplenishRate;
	private int userBurstCapacity;
	private int ttl;
	private boolean active;
	private boolean excluded;
}
