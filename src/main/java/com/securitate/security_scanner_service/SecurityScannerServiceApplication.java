package com.securitate.security_scanner_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class SecurityScannerServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(SecurityScannerServiceApplication.class, args);
	}

}
