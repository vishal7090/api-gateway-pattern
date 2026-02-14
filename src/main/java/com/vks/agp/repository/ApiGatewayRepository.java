package com.vks.agp.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;

import com.vks.agp.entity.ApiGateway;

public interface ApiGatewayRepository extends ReactiveCrudRepository<ApiGateway, Long> {

}
