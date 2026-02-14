package com.vks.agp.exception.handler;

import org.springframework.boot.web.reactive.error.ErrorWebExceptionHandler;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.net.ConnectException;

@Component
@Order(-2) // ensure it runs before default Spring error handler
public class GlobalGatewayExceptionHandler implements ErrorWebExceptionHandler {

	@Override
	public Mono<Void> handle(ServerWebExchange exchange, Throwable ex) {
		// Set status and response headers
		exchange.getResponse().getHeaders().setContentType(MediaType.APPLICATION_JSON);

		if (ex.getCause() instanceof ConnectException || ex instanceof ConnectException) {
			exchange.getResponse().setStatusCode(HttpStatus.SERVICE_UNAVAILABLE);
			String message = "{\"error\": \"Service temporarily unavailable or connection refused.\", " + "\"path\": \""
					+ exchange.getRequest().getPath() + "\"}";
			return exchange.getResponse()
					.writeWith(Mono.just(exchange.getResponse().bufferFactory().wrap(message.getBytes())));
		}

		// Default fallback
		exchange.getResponse().setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR);
		String defaultMessage = "{\"error\": \"Unexpected server error occurred.\", " + "\"path\": \""
				+ exchange.getRequest().getPath() + "\"}";
		return exchange.getResponse()
				.writeWith(Mono.just(exchange.getResponse().bufferFactory().wrap(defaultMessage.getBytes())));
	}
}
