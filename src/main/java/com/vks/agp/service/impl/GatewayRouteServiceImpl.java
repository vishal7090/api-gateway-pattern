package com.vks.agp.service.impl;

import org.springframework.cloud.gateway.event.RefreshRoutesEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import com.vks.agp.service.GatewayRouteService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GatewayRouteServiceImpl implements GatewayRouteService {

	private final ApplicationEventPublisher applicationEventPublisher;

	@Override
	public void refresh() {
		applicationEventPublisher.publishEvent(new RefreshRoutesEvent(this));
	}
}
