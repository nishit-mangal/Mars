package com.Mars.Mars;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.mars.mars.repositories")
@EnableJpaAuditing
public class MarsApplication {

	public static void main(String[] args)throws Exception {
		SpringApplication.run(MarsApplication.class, args);
	}

}
