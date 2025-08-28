package com.test.pdemo;


import org.springframework.context.ApplicationContext;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PdemoApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(PdemoApplication.class, args);
		Hello obj=context.getBean(Hello.class);
		Dev obj1=context.getBean(Dev.class);
		obj1.hi();
		obj.wish();
	}


}
