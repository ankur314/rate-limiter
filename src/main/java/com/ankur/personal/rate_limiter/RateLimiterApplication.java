package com.ankur.personal.rate_limiter;

import com.ankur.personal.rate_limiter.algorithms.*;
import com.ankur.personal.rate_limiter.entities.RateLimitAlgoithm;
import com.ankur.personal.rate_limiter.entities.ThrottlingConfig;
import com.ankur.personal.rate_limiter.services.RateLimiterService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.concurrent.*;

@SpringBootApplication
public class RateLimiterApplication {

	public static void main(String[] args) throws InterruptedException {
		SpringApplication.run(RateLimiterApplication.class, args);
		ThrottlingConfig tc = new ThrottlingConfig(10, 1, 10);
		RateLimiterService rateLimiterService = new RateLimiterService(tc, "client1",
				RateLimitAlgoithm.TOKEN_BUCKET);

		ExecutorService executorService = Executors.newFixedThreadPool(10);
		for (int i = 0; i < 20; i++) {
			executorService.submit(() -> rateLimiterService.allowRequest());
		}
		executorService.awaitTermination(1, TimeUnit.SECONDS);
		executorService.shutdown();
	}

}
