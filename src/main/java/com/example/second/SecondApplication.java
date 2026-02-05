package com.example.second;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SecondApplication {

	public static void main(String[] args) {
		ApplicationContext ac = SpringApplication.run(SecondApplication.class, args);
		 Employee  stu = ac.getBean(Employee.class);
		System.out.println(stu);
		
		}
}
