package com.ncu.event.ConfigServer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
@EnableConfigServer
public class ConfigServerApplication {


	public static void main(String[] args) {
		 String mode = System.getenv("CONFIG_MODE");

		SpringApplication app = new SpringApplication(ConfigServerApplication.class);
		if("native".equalsIgnoreCase(mode)){
			app.setAdditionalProfiles("native");
		}else{
			app.setAdditionalProfiles("git");
		}

		app.run(args);
	}
}
