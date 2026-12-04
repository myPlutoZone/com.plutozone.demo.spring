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
 * File			: Request.java
 * Notes		:
 * History		: [NO][Programmer][Description]
 *				: [20261126214724][pluto#brightsoft.co.kr][CREATE: Initial Release]
 */
package com.plutozone.util.servlet;

import jakarta.servlet.http.HttpServletRequest;

/**
 * @version 1.0.0
 * @author pluto#brightsoft.co.kr
 * 
 * @since 2026-11-26
 * <p>DESCRIPTION:</p>
 * <p>IMPORTANT:</p>
 */
public class Request {
	
	/**
	 * @param HttpServletRequest
	 * @param String(Web Server)
	 * @return String
	 * 
	 * @since 2026-11-26
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	public static String getRemoteAddr(HttpServletRequest request, String webServer) {
		
		String returnValue = "[UNKNOWN IP]";
		
		if (webServer.equalsIgnoreCase("nginx")) {
			returnValue = request.getHeader("X-Forwarded-For");
			if (returnValue == null || returnValue.equals("")) returnValue = request.getRemoteAddr();
		}
		else if (webServer.equalsIgnoreCase("apache"))		returnValue = request.getRemoteAddr();
		else if (webServer.equalsIgnoreCase("tomcat"))		returnValue = request.getRemoteAddr();
		else returnValue = "[UNDEFINED AGENT]";
		
		return returnValue.trim();
	}
}