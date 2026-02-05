package com.example.second;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class EighthApplication {

    public static void main(String[] args) {

        ApplicationContext ac =
            SpringApplication.run(EighthApplication.class, args);

        Employee3 emp = ac.getBean(Employee3.class);
        System.out.println(emp);
    }
}
