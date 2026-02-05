package com.example.second;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Employee1 {
    int id = 1;
    
    String name = "Omkar";
    
    @Autowired
    Department1 dept;
    
    void work() {
    	 dept.work();
    }

	public Employee1() {
		super();
	}

	public Employee1(Department1 dept) {
		super();
		this.dept = dept;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Department1 getDept() {
		return dept;
	}

	public void setDept(Department1 dept) {
		this.dept = dept;
	}

	@Override
	public String toString() {
		return "Employee1 [id=" + id + ", name=" + name + ", dept = " + dept + "]";
	}
	
} 
