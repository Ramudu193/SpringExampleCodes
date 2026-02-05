package com.example.second;

import org.springframework.stereotype.Component;

@Component
public class ITDepartment implements Department1{
    public void work() {
    	System.out.println("Employee shuld work under IT department and build projects");
    }
}
