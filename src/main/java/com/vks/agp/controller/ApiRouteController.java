package com.vks.agp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.vks.agp.entity.ApiRoute;
import com.vks.agp.model.ApiRouteResponse;
import com.vks.agp.model.ApiRouteSaveRequest;
import com.vks.agp.service.ApiRouteService;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/api/routes")
public class ApiRouteController {

	private final ApiRouteService apiRouteService;

	@GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
	public Mono<List<ApiRouteResponse>> findApiRoutes() {
		return apiRouteService.findApiRoutes().map(this::convertApiRouteIntoApiRouteResponse).collectList()
				.subscribeOn(Schedulers.boundedElastic());
	}

	@GetMapping(path = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
	public Mono<ApiRouteResponse> findApiRoute(@PathVariable Long id) {
		return apiRouteService.findApiRoute(id).map(this::convertApiRouteIntoApiRouteResponse)
				.subscribeOn(Schedulers.boundedElastic());
	}

	@PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseStatus(HttpStatus.CREATED)
	public Mono<?> createApiRoute(@RequestBody @Validated ApiRouteSaveRequest apiRouteSaveRequest) {
		return apiRouteService.createApiRoute(apiRouteSaveRequest).subscribeOn(Schedulers.boundedElastic());
	}

	@PutMapping(path = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public Mono<?> updateApiRoute(@PathVariable Long id,
			@RequestBody @Validated ApiRouteSaveRequest apiRouteSaveRequest) {
		return apiRouteService.updateApiRoute(id, apiRouteSaveRequest).subscribeOn(Schedulers.boundedElastic());
	}

	@DeleteMapping(path = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public Mono<?> deleteApiRoute(@PathVariable Long id) {
		return apiRouteService.deleteApiRoute(id).subscribeOn(Schedulers.boundedElastic());
	}

	private ApiRouteResponse convertApiRouteIntoApiRouteResponse(ApiRoute apiRoute) {
		return ApiRouteResponse.builder().id(apiRoute.getId()).path(apiRoute.getPath()).method(apiRoute.getMethod())
				.uri(apiRoute.getUri()).build();
	}
}
