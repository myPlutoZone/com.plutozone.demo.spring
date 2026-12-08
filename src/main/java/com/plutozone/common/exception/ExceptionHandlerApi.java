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
 * File			: ExceptionHandlerApi.java
 * Notes		:
 * History		: [NO][Programmer][Description]
 *				: [20261123174514][pluto#plutozone.com][CREATE: Initial Release]
 *				: [20261130162700][pluto#plutozone.com][UPDATE: Change Response Status(200)]
 */
package com.plutozone.common.exception;

import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.server.ResponseStatusException;

import com.plutozone.util.servlet.Request;

import jakarta.servlet.http.HttpServletRequest;

/**
 * @version 1.0.0
 * @author pluto#plutozone.com
 * 
 * @since 2026-11-23
 * <p>DESCRIPTION:</p>
 * <p>IMPORTANT:</p>
 */
@RestControllerAdvice(annotations = RestController.class)
public class ExceptionHandlerApi {
	
	private static final Logger logger = LoggerFactory.getLogger(ExceptionHandlerApi.class);
	
	/**
	 * @param ResponseStatusException
	 * @param HandlerMethod
	 * @param HttpServletRequest
	 * @return ResponseEntity
	 * 
	 * @since 2026-11-18
	 * <p>DESCRIPTION: BAD REQUEST(400)</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@ExceptionHandler(value = ResponseStatusException.class, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> handleResponseStatusException(ResponseStatusException e, HandlerMethod handlerMethod, HttpServletRequest request) {
		
		String code = Integer.toString(e.getStatusCode().value());
		logging(code, e, handlerMethod, request);
		
		return ResponseEntity
				.status(e.getStatusCode())
				.body(Map.of("code", code
					, "message", e.getReason()
				));
	}
	
	/**
	 * @param IllegalArgumentException
	 * @param HandlerMethod
	 * @param HttpServletRequest
	 * @return ResponseEntity
	 * 
	 * @since 2026-11-18
	 * <p>DESCRIPTION: BAD REQUEST(400)</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@ExceptionHandler(value = IllegalArgumentException.class, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> handleIllegalArgument(IllegalArgumentException e, HandlerMethod handlerMethod, HttpServletRequest request) {
		
		String code = "400";
		logging(code, e, handlerMethod, request);
		
		return ResponseEntity
				.badRequest()
				.body(Map.of("code", code
					, "message", e.getMessage()
				));
	}
	
	/**
	 * @param Exception
	 * @param HandlerMethod
	 * @param HttpServletRequest
	 * @return ResponseEntity
	 * 
	 * @since 2026-11-18
	 * <p>DESCRIPTION: INTERNAL SERVER ERROR(500)</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@ExceptionHandler(value = Exception.class, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<Map<String, Object>> handleException(Exception e, HandlerMethod handlerMethod, HttpServletRequest request) {
		
		String code = "500";
		logging(code, e, handlerMethod, request);
		
		Map<String, Object> result = new HashMap<>();
		result.put("code", code);
		result.put("message", "INTERNAL SERVER ERROR");
		
		return ResponseEntity
				.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body(result);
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
		
		logger.error("REGION ***************************[COMMON.EXCEPTIONHANDLER.API({})]***************************", code);
		logger.error("Source      : {}.{}()", controllerName, methodName);
		logger.error("URI(Method) : {}({})", request.getRequestURI(), request.getMethod());
		logger.error("Message     : {}", e.getMessage());
		logger.error("IP          : {}", Request.getRemoteAddr(request, "nginx"));
		logger.error("END REGION ************************************************************************************\n");
	}
}