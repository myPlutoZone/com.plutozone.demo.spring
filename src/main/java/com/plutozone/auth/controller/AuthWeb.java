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
 * File			: AuthWeb.java
 * Notes		:
 * History		: [NO][Programmer][Description]
 *				: [20261105164100][pluto#plutozone.com][CREATE: Initial Release]
 *				: [20261111162516][pluto#plutozone.com][DELETE: API Method(AuthApi)]
 *				: [20261130153100][pluto#plutozone.com][DELETE: Logger(ExceptionHandlerWeb)]
 */
package com.plutozone.auth.controller;

import com.plutozone.auth.service.AuthSrvc;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

/**
 * @version 1.0.0
 * @author pluto#plutozone.com
 * 
 * @since 2026-11-05
 * <p>DESCRIPTION:</p>
 * <p>IMPORTANT:</p>
 */
@Controller("com.plutozone.auth.controller.AuthWeb")
public class AuthWeb {
	
	private final AuthSrvc authSrvc;
	
	public AuthWeb(AuthSrvc authSrvc) {
		this.authSrvc = authSrvc;
	}
	
	/**
	 * @param String(email)
	 * @param String(password)
	 * @param HttpServletResponse
	 * @return String
	 * 
	 * @since 2026-11-05
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@PostMapping("/auth/login.web")
	String login(@RequestParam String email, @RequestParam String password, HttpServletResponse response) {
		
		String token = authSrvc.login(email, password);
		Cookie c = new Cookie("accessToken", token);
		c.setHttpOnly(true);
		c.setSecure(true); // HTTPS in production
		c.setPath("/");
		c.setMaxAge(900);
		response.addCookie(c);
		
		return "redirect:/posts.web";
	}
	
	/**
	 * @return String
	 * 
	 * @since 2026-11-05
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@GetMapping("/auth/login.web")
	String login() {
		return "auth/login";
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
	@PostMapping("/auth/signup.web")
	String signup(@RequestParam("email") String email, @RequestParam("password") String password, @RequestParam("nmNick") String nmNick) {
		
		// [2026-11-12][pluto#plutozone.com][TODO-권장: @RequestParam을 DTO로 변경]
		authSrvc.signup(email, password, nmNick);
		
		// [2026-12-14][pluto#plutozone.com][TODO-개선: 정상적으로 가입 완료 시 안내 후 즉시 로그인 처리 여부]
		return "redirect:/auth/login.web?registered";
	}
	
	/**
	 * @return ModelAndView
	 * 
	 * @since 2026-11-05
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@GetMapping("/auth/signup.web")
	ModelAndView signup() {
		
		ModelAndView mav = new ModelAndView("redirect:/error.web");
		mav.setViewName("auth/signup");
		
		return mav;
	}
}