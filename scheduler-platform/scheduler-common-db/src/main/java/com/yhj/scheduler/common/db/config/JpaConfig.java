package com.yhj.scheduler.common.db.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * JPA 配置类
 */
@Configuration
@EnableJpaAuditing
@EnableJpaRepositories(basePackages = "com.yhj.scheduler")
public class JpaConfig {
}