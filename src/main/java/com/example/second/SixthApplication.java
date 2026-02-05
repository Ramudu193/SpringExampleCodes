package com.example.second;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SixthApplication {

    public static void main(String[] args) {

        ApplicationContext ac =
                SpringApplication.run(SixthApplication.class, args);

        Employee1 e = ac.getBean(Employee1.class);
        e.work();
    }
}
