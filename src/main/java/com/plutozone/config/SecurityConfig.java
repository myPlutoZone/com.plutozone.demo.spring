/**
 * YOU ARE STRICTLY PROHIBITED TO COPY, DISCLOSE, DISTRIBUTE, MODIFY OR USE THIS DOCUMENT IN PART OR AS A WHOLE WITHOUT THE PRIOR WRITTEN CONSENT OF PLUTOZONE.COM.
 * PLUTOZONE.COM OWNS THE INTELLECTUAL PROPERTY RIGHTS IN AND TO THIS DOCUMENT.
 * COPYRIGHT © 2026 PLUTOZONE.COM ALL RIGHTS RESERVED.
 *
 * plutozone.com의 사전 서면 동의 없이 본 문서의 전부 또는 일부를 복사, 공개, 배포, 수정하거나 사용하는 행위는 엄격히 금지됩니다.
 * 본 문서에 대한 지적재산권은 plutozone.com이 보유하고 있습니다.
 * Copyright © 2026 plutozone.com All Rights Reserved.
 *
 *
 * Program		: com.plutozone.demo.spring
 * Description	:
 * Environment	: JRE 21 or more
 * File			: SecurityConfig.java
 * Notes		:
 * History		: [NO][Programmer][Description]
 *				: [20261105164100][pluto#plutozone.com][CREATE: Initial Release]
 */
package com.plutozone.config;

import com.plutozone.common.filter.JwtFilter;

import jakarta.servlet.DispatcherType;

import org.springframework.context.annotation.*;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;

/**
 * @version 1.0.0
 * @author pluto#plutozone.com
 * 
 * @since 2026-11-05
 * <p>DESCRIPTION:</p>
 * <p>IMPORTANT:</p>
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {
	
	/**
	 * @return PasswordEncoder
	 * 
	 * @since 2026-11-05
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@Bean
	PasswordEncoder passwordEncoder() {
		return Argon2PasswordEncoder.defaultsForSpringSecurity_v5_8();
	}
	
	/**
	 * @return JwtFilter
	 * 
	 * @since 2026-11-05
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@Bean
	JwtFilter JwtFilter() {
		return new JwtFilter();
	}
	
	/**
	 * @param Environment
	 * @return CorsConfigurationSource
	 * 
	 * @since 2026-12-11
	 * <p>DESCRIPTION: CORS is handled by Spring Security so preflight requests are processed before authentication. Add trusted frontend origins to security.cors.allowed-origins in application.properties.</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@Bean
	CorsConfigurationSource corsConfigurationSource(Environment environment) {
		var configuration	= new CorsConfiguration();
		var allowedOrigins	= environment.getProperty("security.cors.allowed-origins", "");
		
		configuration.setAllowedOrigins(Arrays.stream(allowedOrigins.split(","))
				.map(String::trim)
				.filter(origin -> !origin.isEmpty())
				.toList());
		configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PATCH", "DELETE", "OPTIONS"));
		configuration.setAllowedHeaders(Arrays.asList("*"));
		configuration.setAllowCredentials(true);
		
		var source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/v1/**", configuration);
		return source;
	}
	
	/**
	 * @param HttpSecurity
	 * @param JwtFilter
	 * @throws Exception
	 * @return SecurityFilterChain
	 * 
	 * @since 2026-11-05
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http, JwtFilter jwtFilter) throws Exception {
		http.cors(Customizer.withDefaults())
			.csrf(csrf -> csrf.ignoringRequestMatchers("/v1/**"))
			.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
			.authorizeHttpRequests(auth -> auth
				.requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
				.dispatcherTypeMatchers(DispatcherType.ERROR, DispatcherType.FORWARD).permitAll()
				.requestMatchers("/", "/auth/**", "/v1/auth/**", "/static/**", "/error.web").permitAll()
				.requestMatchers("/posts.web", "/v1/posts/**").authenticated()
				.anyRequest().permitAll())
			.formLogin(form -> form.disable())
			/* [2026-12-10][pluto#plutozone.com][REPORT: Development Mode]
			.exceptionHandling(exception -> exception
				.authenticationEntryPoint((request, response, e) -> response.sendRedirect("/auth/login.web")))
			*/
			.logout(logout -> logout
				.logoutUrl("/auth/logout.web")
				.logoutSuccessUrl("/auth/login.web?logout")
				.clearAuthentication(true).invalidateHttpSession(true).deleteCookies("accessToken"));
		return http.build();
	}
}
