package com.victorhugo.hotel;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableCaching
@EnableScheduling
@SpringBootApplication
public class EclipseHotelApplication {
	public static void main(String[] args) {
        SpringApplication.run(EclipseHotelApplication.class, args);
	}

}
