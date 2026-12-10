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
 * File			: SystemCtrl.java
 * Notes		:
 * History		: [NO][Programmer][Description]
 *				: [20261112174106][pluto#plutozone.com][CREATE: Initial Release]
 */
package com.plutozone.common.controller;

import com.plutozone.common.Common;
import com.plutozone.util.servlet.Request;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;

import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

/**
 * @version 1.0.0
 * @author pluto#plutozone.com
 * 
 * @since 2026-11-12
 * <p>DESCRIPTION:</p>
 * <p>IMPORTANT:</p>
 */
@Controller("com.plutozone.common.controller.SystemCtrl")
public class SystemCtrl extends Common {
	
	private static final Logger logger = LoggerFactory.getLogger(SystemCtrl.class);
	
	/**
	 * @param code(HTTP Error Code)
	 * @param HttpServletRequest
	 * @return ModelAndView
	 * 
	 * @since 2026-11-18
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@RequestMapping(value = "/error.web", produces = MediaType.TEXT_HTML_VALUE)
	public ModelAndView errorWeb(@RequestParam(value = "code", required = false) String code, HttpServletRequest request) {
		
		ModelAndView mav = new ModelAndView();
		
		try {
			
			Object status		= request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
			Object exception	= request.getAttribute(RequestDispatcher.ERROR_EXCEPTION);
			Object requestURI	= request.getAttribute(RequestDispatcher.ERROR_REQUEST_URI);
			Object method		= request.getAttribute(RequestDispatcher.ERROR_METHOD);
			Object servletName	= request.getAttribute(RequestDispatcher.ERROR_SERVLET_NAME);
			Object queryString	= request.getAttribute(RequestDispatcher.ERROR_QUERY_STRING);
			
			// code(URL 파라미터 우선) 없으면 Servlet Container가 전달한 오류 속성(status, exception) 사용
			if (code == null || code.isEmpty()) {
				code = status != null ? status.toString() : "exception";
			}
			
			logging(code, status, exception, requestURI, method, servletName, queryString, request);
			
			mav.addObject("code", code);
			mav.setViewName("common/error");
		}
		catch (Exception e) {
			loggerError(logger, this, e);
		}
		finally {}
		
		return mav;
	}
	
	/**
	 * @param code(HTTP Error Code)
	 * @param HttpServletRequest
	 * @return ModelAndView
	 * 
	 * @since 2026-11-27
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@RequestMapping(value = "/error.web", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity<Map<String, Object>> errorApi(@RequestParam(value = "code", required = false) String code, HttpServletRequest request) {
		
		Map<String, Object> result	= new HashMap<>();
		int responseStatus			= HttpStatus.INTERNAL_SERVER_ERROR.value();
		
		try {
			
			Object status		= request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
			Object exception	= request.getAttribute(RequestDispatcher.ERROR_EXCEPTION);
			Object requestURI	= request.getAttribute(RequestDispatcher.ERROR_REQUEST_URI);
			Object method		= request.getAttribute(RequestDispatcher.ERROR_METHOD);
			Object servletName	= request.getAttribute(RequestDispatcher.ERROR_SERVLET_NAME);
			Object queryString	= request.getAttribute(RequestDispatcher.ERROR_QUERY_STRING);
			
			// code(URL 파라미터 우선) 없으면 Servlet Container가 전달한 오류 속성(status, exception) 사용
			if (code == null || code.isEmpty()) {
				code = status != null ? status.toString() : "exception";
			}
			
			logging(code, status, exception, requestURI, method, servletName, queryString, request);
			
			String message = "MESSAGE";
			switch(code) {
				case "400" : message = "BAD REQUEST";						break;
				case "401" : message = "UNAUTHORIZED";						break;
				case "403" : message = "ACCESS DENITED";					break;
				case "404" : message = "FILE NOT FOUND";					break;
				case "405" : message = "METHOD NOT ALLOWED";				break;
				case "408" : message = "REQUEST TIMEOUT";					break;
				case "415" : message = "FORMAT NOT SUPPORTED";				break;
				case "500" : message = "INTERNAL SERVER ERROR";				break;
				case "503" : message = "SERVICE UNAVAILABLE";				break;
				case "exception" : message = "EXCEPTION";					break;
				case "servletException" : message = "SERVLET EXCEPTION";	break;
				default : message = "UNKNOWN";
			}
			
			result.put("code", code);
			result.put("message", message);
			
			if (status instanceof Integer errorStatus) {
				responseStatus = errorStatus;
			}
			else if (code != null && code.matches("\\d{3}")) {
				responseStatus = Integer.parseInt(code);
			}
		}
		catch (Exception e) {
			loggerError(logger, this, e);
		}
		finally {}
		
		// [2026-12-09][pluto@plutozone.com][UPDATE: responseStatus]
		return ResponseEntity
				.status(responseStatus)
				.body(result);
		
		/*
		return ResponseEntity
				.status(Integer.parseInt(code))
				// .status(HttpStatus.NOT_FOUND)
				.body(result);
		*/
	}
	
	/**
	 * @param Object(code)
	 * @param Object(status)
	 * @param Object(exception)
	 * @param Object(requestURI)
	 * @param Object(method)
	 * @param Object(servletName
	 * @param Object(queryString)
	 * @param HttpServletRequest
	 * 
	 * @since 2026-12-04
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	public static void logging(Object code, Object status, Object exception, Object requestURI, Object method, Object servletName, Object queryString, HttpServletRequest request) {
		logger.error("REGION ***************************[COMMON.ERROR]***************************");
		logger.error("Code(Status)             : {}({})", code, status);
		logger.error("Exception                : {}", exception);
		logger.error("Request URI(Method)      : {}({})", requestURI, method);
		logger.error("ServletName(QueryString) : {}({})", servletName, queryString);
		logger.error("IP                       : {}", Request.getRemoteAddr(request, "nginx"));
		logger.error("END REGION ***********************[COMMON.ERROR]***************************\n");
	}
	
	/**
	 * @return ResponseEntity
	 * 
	 * @since 2026-11-12
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@GetMapping("/.well-known/appspecific/com.chrome.devtools.json")
	public ResponseEntity<Void> chromeDevTools() {
		
		try {
			return ResponseEntity.noContent().build();
		}
		catch (Exception e) {
			loggerError(logger, this, e);
		}
		finally {}
		
		return null;
	}
}