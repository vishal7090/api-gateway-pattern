package com.vks.agp.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.server.ServerWebExchange;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Objects;

@Slf4j
public class IpUtil {

	public static String getClientIp(ServerWebExchange exchange) {
		String ipAddress = exchange.getRequest().getHeaders().getFirst("X-Forwarded-For");
		if (Objects.isNull(ipAddress)) {
			if (exchange.getRequest().getRemoteAddress() != null) {
				ipAddress = exchange.getRequest().getRemoteAddress().getAddress().getHostAddress();
			}
		}

		if ("0:0:0:0:0:0:0:1".equalsIgnoreCase(ipAddress)) {
			try {
				InetAddress.getLocalHost().getHostAddress();
			} catch (UnknownHostException e) {
				log.error(e.getMessage());
			}
		}

		return ipAddress != null ? ipAddress : "unknown";
	}
}
