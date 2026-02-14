package com.vks.agp.properties.model;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;

import com.vks.agp.locator.enumeration.RouteLocatorType;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@Getter
@Setter
@ToString
@RefreshScope
@ConfigurationProperties(prefix = "route.locator.props")
public class RouteLocatorProps {

	private String type;

	public RouteLocatorProps() {
		type = RouteLocatorType.BASIC.name();
	}

}
