package com.vks.agp.listener;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class RouteLoggingListener {

	private final RouteLocator routeLocator;

	@EventListener(ApplicationReadyEvent.class)
	public void logRouteOnStartup() {
		routeLocator.getRoutes()
				.doOnNext(
						route -> log.info("Route Registered: ID: {}, Order={}, Predicates={}, Filters={}, Metadata={}",
								route.getId(), route.getOrder(), route.getUri(), route.getPredicate(),
								route.getFilters(), route.getMetadata(), route.getUri()))
				.doOnError(error -> log.error("Error reading routes: {}", error.getMessage())).subscribe();
	}

}
