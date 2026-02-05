package com.example.second;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class seventhApplication {

	public static void main(String[] args) {
		ApplicationContext ac = SpringApplication.run(seventhApplication.class,args);
		
		Employee2 e = ac.getBean(Employee2.class);
		System.out.println(e);
	}

}
