package com.qinglan.server;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching // 开启 Spring Cache 缓存功能
@MapperScan("com.qinglan.server.mapper") // 扫描所有业务模块下的 mapper
public class QinglanServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(QinglanServerApplication.class, args);
	}

}
