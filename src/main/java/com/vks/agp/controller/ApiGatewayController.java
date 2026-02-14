package com.vks.agp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.vks.agp.entity.ApiGateway;
import com.vks.agp.model.ApiGatewayResponse;
import com.vks.agp.model.ApiGatewaySaveRequest;
import com.vks.agp.service.ApiGatewayService;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/api/gateways")
public class ApiGatewayController {

	private final ApiGatewayService apiGatewayService;

	@GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
	public Mono<List<ApiGatewayResponse>> findApiGateways() {
		return apiGatewayService.findApiGateways().map(this::convertApiGatewayIntoApiGatewayResponse).collectList()
				.subscribeOn(Schedulers.boundedElastic());
	}

	@GetMapping(path = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
	public Mono<ApiGatewayResponse> findApiGateway(@PathVariable Long id) {
		return apiGatewayService.findApiGateway(id).map(this::convertApiGatewayIntoApiGatewayResponse)
				.subscribeOn(Schedulers.boundedElastic());
	}

	@PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseStatus(HttpStatus.CREATED)
	public Mono<?> createApiGateway(@RequestBody @Validated ApiGatewaySaveRequest apiGatewaySaveRequest) {
		return apiGatewayService.createApiGateway(apiGatewaySaveRequest).subscribeOn(Schedulers.boundedElastic());
	}

	@PutMapping(path = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public Mono<?> updateApiGateway(@PathVariable Long id,
			@RequestBody @Validated ApiGatewaySaveRequest apiGatewaySaveRequest) {
		return apiGatewayService.updateApiGateway(id, apiGatewaySaveRequest).subscribeOn(Schedulers.boundedElastic());
	}

	@DeleteMapping(path = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public Mono<?> deleteApiGateway(@PathVariable Long id) {
		return apiGatewayService.deleteApiGateway(id).subscribeOn(Schedulers.boundedElastic());
	}

	private ApiGatewayResponse convertApiGatewayIntoApiGatewayResponse(ApiGateway apiGateway) {
		return ApiGatewayResponse.builder().id(apiGateway.getId()).serviceName(apiGateway.getServiceName())
				.uri(apiGateway.getUri()).build();
	}
}
