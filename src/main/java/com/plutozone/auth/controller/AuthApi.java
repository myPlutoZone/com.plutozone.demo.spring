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
 * File			: AuthApi.java
 * Notes		:
 * History		: [NO][Programmer][Description]
 *				: [20261111162516][pluto#brightsoft.co.kr][CREATE: Initial Release]
 *				: [20261130153100][pluto#brightsoft.co.kr][UPDATE: @Controller and @ResponseBody to @RestController(ExceptionHandlerApi]
 *				: [20261130153100][pluto#brightsoft.co.kr][DELETE: Logger(ExceptionHandlerApi)]
 *				: [20261130153100][pluto#brightsoft.co.kr][INSERT: @RequiredArgsConstructor(private final AuthSrvc authSrvc)]
 */
package com.plutozone.auth.controller;

import com.plutozone.auth.service.AuthSrvc;
import com.plutozone.member.dto.MemberDto;

import jakarta.validation.Valid;
import java.util.Map;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * @version 1.0.0
 * @author pluto#brightsoft.co.kr
 * 
 * @since 2026-11-11
 * <p>DESCRIPTION:</p>
 * <p>IMPORTANT:</p>
 */
@RestController("com.plutozone.auth.controller.AuthApi")
@RequiredArgsConstructor
public class AuthApi {
	
	private final AuthSrvc authSrvc;
	
	/**
	 * @return ResponseEntity
	 * 
	 * @since 2026-11-11
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@PostMapping("/v1/auth/logout")
	ResponseEntity<Void> logout() {
		// [2026-11-11][pluto#brightsoft.co.kr][TODO-개선: JWT access tokens are non-state. Client must discard the token. For immediate server-side revocation, use Redis or JTI deny-list]
		return ResponseEntity.noContent().build();
	}
	
	/**
	 * @param MemberDto
	 * @return ResponseEntity
	 * 
	 * @since 2026-11-11
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@PostMapping("/v1/auth/login")
	ResponseEntity<?> login(@Valid @RequestBody MemberDto memberDto) {
		String token = authSrvc.login(memberDto.email(), memberDto.password());
		
		// [2026-11-11][pluto#brightsoft.co.kr][TODO-개선: 요청 및 응답에 header/body 구조 적용 및 규격서 제공 등]
		if (token == null || token.isBlank()) {
			return ResponseEntity
					.status(HttpStatus.UNAUTHORIZED)
					.body(Map.of("message", "이메일 또는 비밀번호가 올바르지 않습니다!"));
		}
		else {
			return ResponseEntity
					.ok(Map.of("accessToken", token, "tokenType", "Bearer"));
					// .ok(Map.of("accessToken", token, "tokenType", "Bearer", "member", memberDto));
		}
	}
	
	/**
	 * @param MemberDto
	 * @return ResponseEntity
	 * 
	 * @since 2026-11-11
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@PostMapping("/v1/auth/signup")
	ResponseEntity<?> signup(@Valid @RequestBody MemberDto memberDto) {
		
		authSrvc.signup(memberDto.email(), memberDto.password(), memberDto.nmNick());
		
		// [2026-11-11][pluto#brightsoft.co.kr][TODO-개선: 요청 및 응답에 header/body 구조 적용 및 규격서 제공 등]
		return ResponseEntity
					.status(HttpStatus.CREATED)
					.body(Map.of("message", "created"));
	}
}