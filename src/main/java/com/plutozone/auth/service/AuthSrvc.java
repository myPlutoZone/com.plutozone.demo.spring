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
 * File			: AuthSrvc.java
 * Notes		:
 * History		: [NO][Programmer][Description]
 *				: [20261105164100][pluto#plutozone.com][CREATE: Initial Release]
 */
package com.plutozone.auth.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.plutozone.auth.dto.AuthDto;
import com.plutozone.common.service.JwtSrvc;
import com.plutozone.member.mapper.MemberMppr;

/**
 * @version 1.0.0
 * @author pluto#plutozone.com
 * 
 * @since 2026-11-05
 * <p>DESCRIPTION:</p>
 * <p>IMPORTANT:</p>
 */
@Service("com.plutozone.auth.service.AuthSrvc")
public class AuthSrvc {
	
	private final MemberMppr		memberMppr;
	private final PasswordEncoder	passwordEncoder;
	private final JwtSrvc			jwtSrvc;

	public AuthSrvc(MemberMppr memberMppr, PasswordEncoder passwordEncoder, JwtSrvc jwtSrvc) {
		this.memberMppr			= memberMppr;
		this.passwordEncoder	= passwordEncoder;
		this.jwtSrvc			= jwtSrvc;
	}
	
	/**
	 * @param String(email)
	 * @param String(password)
	 * @return String
	 * 
	 * @since 2026-11-05
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	public String login(String email, String password) {
		
		AuthDto authDto = memberMppr.login(email.trim().toLowerCase());
		
		if (authDto == null || !passwordEncoder.matches(password, authDto.password())) {
			throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "[Service] Unauthorized(invalid ID or Password)!");
			// throw new IllegalArgumentException("[Service] invalid credentials!");
		}
		
		return jwtSrvc.issue(authDto.seqMbr(), authDto.email(), authDto.nmNick());
	}
	
	/**
	 * @param String(email)
	 * @param String(password)
	 * @param String(nickname)
	 * @return String
	 * 
	 * @since 2026-11-05
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@Transactional
	public void signup(String email, String password, String nmNick) {
		
		String normalized = email.trim().toLowerCase();
		
		if (memberMppr.login(normalized) != null)
			throw new IllegalArgumentException("[Service] email already exists!");
		
		memberMppr.insert(normalized, passwordEncoder.encode(password), nmNick);
	}
}