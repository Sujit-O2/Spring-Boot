package com.sujit.sujit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.sujit.sujit")

public class SujitApplication {

	public static void main(String[] args) {
		SpringApplication.run(SujitApplication.class, args);



	}

}
