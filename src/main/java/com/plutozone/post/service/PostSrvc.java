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
 * File			: PostSrvc.java
 * Notes		:
 * History		: [NO][Programmer][Description]
 *				: [20261105164100][pluto#brightsoft.co.kr][CREATE: Initial Release]
 */
package com.plutozone.post.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.plutozone.post.dto.PostDto;
import com.plutozone.post.mapper.PostMppr;

import java.util.List;

/**
 * @version 1.0.0
 * @author pluto#brightsoft.co.kr
 * 
 * @since 2026-11-05
 * <p>DESCRIPTION:</p>
 * <p>IMPORTANT:</p>
 */
@Service("com.plutozone.post.service.PostSrvc")
public class PostSrvc {
	
	private final PostMppr mapper;
	
	public PostSrvc(PostMppr mapper) {
		this.mapper = mapper;
	}
	
	/**
	 * @param long(seq_post)
	 * @return PostDto
	 * 
	 * @since 2026-11-05
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	public PostDto select(long seq_post) {
		return mapper.select(seq_post);
	}
	
	/**
	 * @param String(title)
	 * @param String(content)
	 * @param long(register)
	 * @return String
	 * 
	 * @since 2026-11-05
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@Transactional
	public void insert(String title, String content, long register) {
		mapper.insert(title, content, register);
	}
	
	/**
	 * @param int(page)
	 * @param int(size)
	 * @return List<PostDto>
	 * 
	 * @since 2026-11-05
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	public List<PostDto> list(int page, int size) {
		int safeSize = Math.min(Math.max(size, 1), 100);
		long offset = (long) Math.max(page - 1, 0) * safeSize;
		return mapper.list(offset, safeSize);
	}
}