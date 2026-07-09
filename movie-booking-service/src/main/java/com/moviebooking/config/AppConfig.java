package com.moviebooking.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.web.client.RestClient;

@Configuration
public class AppConfig {

	// this is a loadbalanced client
	// to resolve the name of other services
	// loadbalancer does a lookup in the registry
	@Bean
	@LoadBalanced
	RestClient.Builder loadBalancedbuilder() {
		return RestClient.builder();
	}

	// this is to register to eureka
	@Bean
	@Primary
	RestClient.Builder builder() {
		return RestClient.builder();
	}
}
