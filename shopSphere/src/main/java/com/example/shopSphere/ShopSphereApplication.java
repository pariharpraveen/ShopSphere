package com.example.shopSphere;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.boot.SpringApplication;
@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditorAwareImpl")
@EnableCaching
@ConfigurationPropertiesScan
public class ShopSphereApplication {

	public static void main(String[] args) {

        SpringApplication.run(ShopSphereApplication.class, args);
	}

}
