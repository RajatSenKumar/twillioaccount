package com.twilliosms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class TwillioaccountApplication {

	private static final Logger logger = LoggerFactory.getLogger(TwillioaccountApplication.class);

	public static void main(String[] args) {
		logger.info("Application started.");
		SpringApplication.run(TwillioaccountApplication.class, args);
	}
}