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
 * File			: JwtFilter.java
 * Notes		:
 * History		: [NO][Programmer][Description]
 *				: [20261105164100][pluto#plutozone.com][CREATE: Initial Release]
 */
package com.plutozone.common.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import com.plutozone.common.service.JwtSrvc;
import com.plutozone.util.servlet.Request;

import java.io.IOException;

/**
 * @version 1.0.0
 * @author pluto#plutozone.com
 * 
 * @since 2026-11-05
 * <p>DESCRIPTION:</p>
 * <p>IMPORTANT:</p>
 */
public class JwtFilter extends OncePerRequestFilter {
	
	private static final Logger logger = LoggerFactory.getLogger(JwtFilter.class);
	
	private final JwtSrvc jwtSrvc = new JwtSrvc();
	
	/**
	 * @param HttpServletRequest
	 * @param HttpServletResponse
	 * @param FilterChain
	 * @throws ServletException, IOException
	 * 
	 * @since 2026-11-05
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws ServletException, IOException {
		
		String token = bearer(request);
		
		if (token == null)
			token = cookie(request, "accessToken");
		
		if (token != null) {
			try {
				var claims		= jwtSrvc.parse(token).getPayload();
				long seqMbr		= claims.get("seqMbr", Number.class).longValue();
				String email	= claims.getSubject();
				String nmNick	= claims.get("nmNick", String.class);
				
				var auth = new UsernamePasswordAuthenticationToken(new AuthMember(seqMbr, email, nmNick), null, AuthorityUtils.createAuthorityList("ROLE_USER"));
				SecurityContextHolder.getContext().setAuthentication(auth);
			}
			catch (Exception e) {
				logger.error("REGION ***************************[COMMON.JWTFILTER]***************************");
				logger.error("Message: {}", e.getMessage(), e);
				logger.error("IP     : {}", Request.getRemoteAddr(request, "nginx"));
				logger.error("END REGION ***********************[COMMON.JWTFILTER]***************************\n");
			}
		}
		chain.doFilter(request, response);
	}
	
	/**
	 * @param HttpServletRequest
	 * @return String
	 * 
	 * @since 2026-11-05
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	private String bearer(HttpServletRequest request) {
		String header = request.getHeader("Authorization");
		return header != null && header.startsWith("Bearer ") ? header.substring(7) : null;
	}
	
	/**
	 * @param HttpServletRequest
	 * @param name
	 * @return String
	 * 
	 * @since 2026-11-05
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	private String cookie(HttpServletRequest request, String name) {
		if (request.getCookies() == null)
			return null;
		for (Cookie c : request.getCookies())
			if (name.equals(c.getName()))
				return c.getValue();
		return null;
	}
	
	/**
	 * @param long
	 * @param String
	 * @param String
	 * 
	 * @since 2026-11-05
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	public record AuthMember(long seqMbr, String email, String nmNick) {}
}