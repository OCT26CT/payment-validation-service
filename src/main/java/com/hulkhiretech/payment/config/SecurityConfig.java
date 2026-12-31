package com.hulkhiretech.payment.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.logout.LogoutFilter;

import com.hulkhiretech.payment.security.HmacFilter;
import com.hulkhiretech.payment.service.interfaces.HmacSha256Service;
import com.hulkhiretech.payment.util.JsonUtil;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	private final HmacSha256Service hmacSha256Service;
	private final JsonUtil jsonUtil;

	public SecurityConfig(HmacSha256Service hmacSha256Service, JsonUtil jsonUtil) {
		this.hmacSha256Service = hmacSha256Service;
		this.jsonUtil = jsonUtil;
	}

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http
				.csrf(csrf -> csrf.disable())

				.addFilterAfter(new HmacFilter(hmacSha256Service, jsonUtil), LogoutFilter.class)

				.authorizeHttpRequests(authorize -> authorize
						.anyRequest().authenticated())

				.sessionManagement(session -> session
						.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
 
		return http.build();
	}

}
