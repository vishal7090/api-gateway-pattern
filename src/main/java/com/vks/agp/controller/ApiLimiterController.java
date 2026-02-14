package com.vks.agp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.vks.agp.entity.ApiLimiter;
import com.vks.agp.model.ApiLimiterResponse;
import com.vks.agp.model.ApiLimiterSaveRequest;
import com.vks.agp.service.ApiLimiterService;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/api/limiter")
public class ApiLimiterController {

	private final ApiLimiterService apiLimiterService;

	@GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
	public Mono<List<ApiLimiterResponse>> findApiLimiters() {
		return apiLimiterService.findApiLimiters().map(this::convertApiLimiterIntoApiLimiterResponse).collectList()
				.subscribeOn(Schedulers.boundedElastic());
	}

	@GetMapping(path = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
	public Mono<ApiLimiterResponse> findApiLimiter(@PathVariable Long id) {
		return apiLimiterService.findApiLimiter(id).map(this::convertApiLimiterIntoApiLimiterResponse)
				.subscribeOn(Schedulers.boundedElastic());
	}

	@PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseStatus(HttpStatus.CREATED)
	public Mono<?> createApiLimiter(@RequestBody @Validated ApiLimiterSaveRequest apiLimiterSaveRequest) {
		return apiLimiterService.createApiLimiter(apiLimiterSaveRequest).subscribeOn(Schedulers.boundedElastic());
	}

	@PutMapping(path = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public Mono<?> updateApiLimiter(@PathVariable Long id,
			@RequestBody @Validated ApiLimiterSaveRequest apiLimiterSaveRequest) {
		return apiLimiterService.updateApiLimiter(id, apiLimiterSaveRequest).subscribeOn(Schedulers.boundedElastic());
	}

	@DeleteMapping(path = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public Mono<?> deleteApiLimiter(@PathVariable Long id) {
		return apiLimiterService.deleteApiLimiter(id).subscribeOn(Schedulers.boundedElastic());
	}

	private ApiLimiterResponse convertApiLimiterIntoApiLimiterResponse(ApiLimiter apiLimiter) {
		return ApiLimiterResponse.builder().id(apiLimiter.getId()).uri(apiLimiter.getUri()).path(apiLimiter.getPath())
				.method(apiLimiter.getMethod()).ttl(apiLimiter.getTtl()).active(apiLimiter.isActive())
				.excluded(apiLimiter.isExcluded()).rateLimitType(apiLimiter.getRateLimitType())
				.globalReplenishRate(apiLimiter.getGlobalReplenishRate())
				.globalBurstCapacity(apiLimiter.getGlobalBurstCapacity())
				.userReplenishRate(apiLimiter.getUserReplenishRate())
				.userBurstCapacity(apiLimiter.getUserBurstCapacity()).build();
	}
}
