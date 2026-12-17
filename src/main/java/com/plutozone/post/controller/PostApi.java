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
 * File			: PostApi.java
 * Notes		:
 * History		: [NO][Programmer][Description]
 *				: [20261204160938][pluto#plutozone.com][CREATE: Initial Release]
 */
package com.plutozone.post.controller;

import java.util.Map;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.plutozone.common.filter.JwtFilter.AuthMember;
import com.plutozone.post.dto.PostDto;
import com.plutozone.post.service.PostSrvc;

import lombok.RequiredArgsConstructor;

/**
 * @version 1.0.0
 * @author pluto#plutozone.com
 * 
 * @since 2026-12-04
 * <p>DESCRIPTION:</p>
 * <p>IMPORTANT:</p>
 */
@RestController("com.plutozone.post.controller.PostApi")
@RequiredArgsConstructor
public class PostApi {
	
	private final PostSrvc postSrvc;
	
	/**
	 * @param int(page)
	 * @param int(size)
	 * @return Map<String, Object>
	 * 
	 * @since 2026-12-04
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@GetMapping("/v1/posts")
	Map<String, Object> list(@RequestParam(defaultValue = "1") int page, @RequestParam(defaultValue = "20") int size) {
		return Map.of("page", page, "size", size, "items", postSrvc.list(page, size));
	}
	
	/**
	 * @param long(seqPost)
	 * @return PostDto
	 * 
	 * @since 2026-12-04
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@GetMapping("/v1/posts/{seqPost}")
	PostDto view(@PathVariable long seqPost) {
		return postSrvc.select(seqPost);
	}
	
	/**
	 * @param Map<String, String>
	 * @param AuthMember
	 * @return Map<String, String>
	 * 
	 * @since 2026-12-04
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@PostMapping("/v1/posts")
	Map<String, String> writeProc(@RequestBody Map<String, String> body, @AuthenticationPrincipal AuthMember member) {
		postSrvc.insert(body.getOrDefault("title", ""), body.getOrDefault("content", ""), member.seqMbr());
		return Map.of("message", "created");
	}

}