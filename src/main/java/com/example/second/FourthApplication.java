package com.example.second;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class FourthApplication {
   
	public static void main(String[] args) {
	 
		ApplicationContext ac = SpringApplication.run(FourthApplication.class, args);
		 Driver d =  ac.getBean(Driver.class);
		  
		 System.out.println(d);
	}
}
