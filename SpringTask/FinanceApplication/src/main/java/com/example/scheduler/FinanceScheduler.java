package com.example.scheduler;

import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;



@Component
public class FinanceScheduler {

	
	private static final Logger log = LoggerFactory.getLogger(FinanceScheduler.class);

	 @Scheduled(fixedRate = 60000)
	 public void checkFinanceData() {

		log.info("Finance scheduler running at {}", LocalDateTime.now());

		log.info("Checking loans and investments...");
	}

}
