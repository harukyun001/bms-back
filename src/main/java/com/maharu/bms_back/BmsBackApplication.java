package com.maharu.bms_back;

import jakarta.annotation.PostConstruct;
import org.mybatis.spring.annotation.MapperScan;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.maharu.bms_back.repository")
public class BmsBackApplication {

	public static Logger logger = LoggerFactory.getLogger(BmsBackApplication.class);

	@PostConstruct
	public void init() {
		logger.info("BmsBackApplication initialized.");
	}

	public static void main(String[] args) {
		logger.info("Starting BmsBackApplication...");
		SpringApplication.run(BmsBackApplication.class, args);
		logger.info("Closing BmsBackApplication...");
	}

}
