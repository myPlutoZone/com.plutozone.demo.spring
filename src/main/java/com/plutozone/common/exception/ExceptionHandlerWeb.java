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
 * File			: ExceptionHandlerWeb.java
 * Notes		:
 * History		: [NO][Programmer][Description]
 *				: [20261118153015][pluto#plutozone.com][CREATE: Initial Release]
 *				: [20261130162700][pluto#plutozone.com][UPDATE: Change Response Status(NONE)]
 */
package com.plutozone.common.exception;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import com.plutozone.util.servlet.Request;

/**
 * @version 1.0.0
 * @author pluto#plutozone.com
 * 
 * @since 2026-11-18
 * <p>DESCRIPTION:</p>
 * <p>IMPORTANT:</p>
 */
@ControllerAdvice(annotations = Controller.class)
// @ControllerAdvice(name = "com.plutozone.common.controller.ExceptionHandlerWeb", basePackages = {"com.plutozone.home", "com.plutozone.auth", "com.plutozone.post"})
public class ExceptionHandlerWeb {
	
	private static final Logger logger = LoggerFactory.getLogger(ExceptionHandlerWeb.class);
	
	/**
	 * @param ResponseStatusException
	 * @param HandlerMethod
	 * @param HttpServletRequest
	 * @param HttpServletResponse
	 * @param Model
	 * @return String
	 * 
	 * @since 2026-12-08
	 * <p>DESCRIPTION: ResponseStatusException)</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@ExceptionHandler(value = ResponseStatusException.class, produces = MediaType.TEXT_HTML_VALUE)
	public String handleResponseStatusException(ResponseStatusException e, HandlerMethod handlerMethod, HttpServletRequest request, HttpServletResponse response, Model model) {
		
		String code = Integer.toString(e.getStatusCode().value());
		response.setStatus(e.getStatusCode().value());
		logging(code, e, handlerMethod, request);
		
		model.addAttribute("code", code);
		
		return "common/error";
	}
	
	/**
	 * @param IllegalArgumentException
	 * @param HandlerMethod
	 * @param HttpServletRequest
	 * @param Model
	 * @return String
	 * 
	 * @since 2026-11-18
	 * <p>DESCRIPTION: BAD REQUEST(400)</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@ExceptionHandler(value = IllegalArgumentException.class, produces = MediaType.TEXT_HTML_VALUE)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public String handleIllegalArgument(IllegalArgumentException e, HandlerMethod handlerMethod, HttpServletRequest request, Model model) {
		
		String code = "400";
		logging(code, e, handlerMethod, request);
		
		model.addAttribute("code", code);
		
		return "common/error";
	}
	
	/**
	 * @param Exception
	 * @param HandlerMethod
	 * @param HttpServletRequest
	 * @param Model
	 * @return String
	 * 
	 * @since 2026-11-26
	 * <p>DESCRIPTION: Exception=NOT FOUND(404)</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@ExceptionHandler(value = {NoHandlerFoundException.class, NoResourceFoundException.class}, produces = MediaType.TEXT_HTML_VALUE)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public String handle404(Exception e, HandlerMethod handlerMethod, HttpServletRequest request, Model model) {
		
		String code = "404";
		logging(code, e, handlerMethod, request);
		
		model.addAttribute("code", code);
		
		return "common/error";
	}
	
	/**
	 * @param ServletException
	 * @param HandlerMethod
	 * @param HttpServletRequest
	 * @param Model
	 * @return String
	 * 
	 * @since 2026-11-26
	 * <p>DESCRIPTION: ServletException=INTERNAL SERVER ERROR(500)</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@ExceptionHandler(value = ServletException.class, produces = MediaType.TEXT_HTML_VALUE)
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public String handleServletException(ServletException e, HandlerMethod handlerMethod, HttpServletRequest request, Model model) {
		
		String code = "servletException";
		logging(code, e, handlerMethod, request);
		
		model.addAttribute("code", code);
		
		return "common/error";
	}
	
	/**
	 * @param Exception
	 * @param HandlerMethod
	 * @param HttpServletRequest
	 * @param Model
	 * @return String
	 * 
	 * @since 2026-11-18
	 * <p>DESCRIPTION: INTERNAL SERVER ERROR(500)</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@ExceptionHandler(value = Exception.class, produces = MediaType.TEXT_HTML_VALUE)
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public String handleException(Exception e, HandlerMethod handlerMethod, HttpServletRequest request, Model model) {
		
		String code = "500";
		logging(code, e, handlerMethod, request);
		
		model.addAttribute("code", code);
		
		return "common/error";
	}
	
	/**
	 * @param code(HTTP Status Code)
	 * @param Exception
	 * @param HandlerMethod
	 * @param HttpServletRequest
	 * 
	 * @since 2026-11-26
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	public static void logging(String code, Exception e, HandlerMethod handlerMethod, HttpServletRequest request) {
		
		String controllerName	= handlerMethod != null ? handlerMethod.getBeanType().getName() : "UNKNOWN";
		String methodName		= handlerMethod != null ? handlerMethod.getMethod().getName()   : "UNKNOWN";
		
		logger.error("REGION ***************************[COMMON.EXCEPTIONHANDLER.WEB({})]***************************", code);
		logger.error("Source      : {}.{}()", controllerName, methodName);
		logger.error("URI(Method) : {}({})", request.getRequestURI(), request.getMethod());
		logger.error("Message     : {}", e.getMessage());
		logger.error("IP          : {}", Request.getRemoteAddr(request, "nginx"));
		logger.error("END REGION ************************************************************************************\n");
	}
}