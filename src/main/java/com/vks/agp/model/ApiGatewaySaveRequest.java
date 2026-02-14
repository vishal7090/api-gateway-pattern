package com.vks.agp.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApiGatewaySaveRequest {

	@NotBlank
	private String serviceName;

	@NotBlank
	private String uri;
}
