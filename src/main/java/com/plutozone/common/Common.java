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
 * File			: Common.java
 * Notes		:
 * History		: [NO][Programmer][Description]
 *				: [20261112113632][pluto#brightsoft.co.kr][CREATE: Initial Release]
 */
package com.plutozone.common;

import org.slf4j.Logger;

/**
 * @version 1.0.0
 * @author pluto#brightsoft.co.kr
 * 
 * @since 2026-11-12
 * <p>DESCRIPTION:</p>
 * <p>IMPORTANT:</p>
 */
public class Common {
	
	/**
	 * @param Logger
	 * @param Object
	 * @param Exception
	 * 
	 * @since 2026-11-12
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	public static void loggerError(Logger logger, Object object, Exception e) {
		
		StackWalker walker = StackWalker.getInstance();
		
		String methodName = walker.walk(s -> s.skip(1)
						.findFirst()
						.map(StackWalker.StackFrame::getMethodName)
						.orElse("unknown"));
		logger.error("[{}.{}()] {}", object.getClass().getName(), methodName, e.getMessage(), e);
	}
}