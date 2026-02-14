package com.vks.agp.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "api_limiter")
public class ApiLimiter {

	@Id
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
