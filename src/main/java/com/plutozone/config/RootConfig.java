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
 * File			: RootConfig.java
 * Notes		:
 * History		: [NO][Programmer][Description]
 *				: [20261105164100][pluto#brightsoft.co.kr][CREATE: Initial Release]
 */
package com.plutozone.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.*;
// import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;

/**
 * @version 1.0.0
 * @author pluto#brightsoft.co.kr
 * 
 * @since 2026-11-05
 * <p>DESCRIPTION:</p>
 * <p>IMPORTANT:</p>
 */
@Configuration
@ComponentScan(basePackages = "com.plutozone"
		, excludeFilters = @ComponentScan.Filter(type = FilterType.ANNOTATION
			, classes = {
				org.springframework.stereotype.Controller.class
				, org.springframework.web.bind.annotation.ControllerAdvice.class
				, org.springframework.web.bind.annotation.RestControllerAdvice.class})
	)
@EnableTransactionManagement
@MapperScan("com.plutozone.**.mapper")
@PropertySource("classpath:application.properties")
public class RootConfig {
	
	/**
	 * @return DataSource
	 * 
	 * @since 2026-11-05
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@Bean(destroyMethod = "close")
	DataSource dataSource() {
		HikariConfig hikariConfig = new HikariConfig();
		hikariConfig.setDriverClassName("org.mariadb.jdbc.Driver");
		hikariConfig.setJdbcUrl(System.getenv().getOrDefault("DB_URL", "jdbc:mariadb://localhost:3306/app"));
		hikariConfig.setUsername(System.getenv().getOrDefault("DB_USER", "app"));
		hikariConfig.setPassword(System.getenv().getOrDefault("DB_PASSWORD", "app"));
		hikariConfig.setMaximumPoolSize(Integer.parseInt(System.getenv().getOrDefault("DB_POOL_MAX", "40")));
		hikariConfig.setMinimumIdle(10);
		hikariConfig.setConnectionTimeout(3000);
		hikariConfig.setValidationTimeout(1000);
		hikariConfig.setIdleTimeout(600_000);
		hikariConfig.setMaxLifetime(1_800_000);
		hikariConfig.setLeakDetectionThreshold(0);
		hikariConfig.setPoolName("com.plutozone.demo.spring-hikari");
		return new HikariDataSource(hikariConfig);
	}
	
	/**
	 * @param DataSource
	 * @throws Exception
	 * @return SqlSessionFactory
	 * 
	 * @since 2026-11-05
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@Bean
	SqlSessionFactory sqlSessionFactory(DataSource dataSource) throws Exception {
		SqlSessionFactoryBean sqlSessionFactoryBean = new SqlSessionFactoryBean();
		sqlSessionFactoryBean.setDataSource(dataSource);
		
		sqlSessionFactoryBean.setMapperLocations(new PathMatchingResourcePatternResolver()
						.getResources("classpath:/mapper/*.xml")
		);
		return sqlSessionFactoryBean.getObject();
	}
	
	/**
	 * @param DataSource
	 * @return DataSourceTransactionManager
	 * 
	 * @since 2026-11-05
	 * <p>DESCRIPTION:</p>
	 * <p>IMPORTANT:</p>
	 * <p>EXAMPLE:</p>
	 */
	@Bean
	DataSourceTransactionManager transactionManager(DataSource dataSource) {
		return new DataSourceTransactionManager(dataSource);
	}
}