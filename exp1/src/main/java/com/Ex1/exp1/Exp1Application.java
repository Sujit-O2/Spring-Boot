package com.Ex1.exp1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Exp1Application {

	public static void main(String[] args) {
		SpringApplication.run(Exp1Application.class, args);
		ApplicationContext context=SpringApplication.run(Exp1Application.class,args);
	}

}
