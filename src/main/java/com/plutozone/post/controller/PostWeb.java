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
 * File			: PostWeb.java
 * Notes		:
 * History		: [NO][Programmer][Description]
 *				: [20261105164100][pluto#brightsoft.co.kr][CREATE: Initial Release]
 */
package com.plutozone.post.controller;

import com.plutozone.common.filter.JwtFilter.AuthMember;
import com.plutozone.post.service.PostSrvc;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * @version 1.0.0
 * @author pluto#brightsoft.co.kr
 * 
 * @since 2026-11-05
 * <p>DESCRIPTION:</p>
 * <p>IMPORTANT:</p>
 */
@Controller("com.plutozone.post.controller.PostWeb")
public class PostWeb {
	
	private final PostSrvc postSrvc;
	
	public PostWeb(PostSrvc postSrvc) {
		this.postSrvc = postSrvc;
	}
	
	/**
	 * @param int(page)
	 * @param int(size)
	 * @return String
	 * 
	 * @since 2026-11-05
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@GetMapping("/posts.web")
	String list(@RequestParam(defaultValue = "1") int page, @RequestParam(defaultValue = "20") int size, Model model) {
		model.addAttribute("posts", postSrvc.list(page, size));
		return "post/post";
	}
	
	/**
	 * @param String(title)
	 * @param String(content)
	 * @param AuthMember
	 * @return String
	 * 
	 * @since 2026-11-05
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@PostMapping("/posts.web")
	String writeProc(@RequestParam String title, @RequestParam String content, @AuthenticationPrincipal AuthMember member) {
		postSrvc.insert(title, content, member.seqMbr());
		return "redirect:/posts.web";
	}
}