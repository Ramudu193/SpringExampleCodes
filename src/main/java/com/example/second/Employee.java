package com.example.second;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Employee {
	
   int id;
   String name;  
   Department dept;
   public Employee() {
	super();
}
  @Autowired
   public Employee(@Value("${employee.id}")int id,@Value("${employee.name}") String name, Department dept) {
	super();
	this.id = id;
	this.name = name;
	this.dept = dept;
   }
   @Override
   public String toString() {
	return "Employee [id=" + id + ", name=" + name + ", dept=" + dept + "]";
   }

   public int getId() {
	return id;
   }

   public void setId(int id) {
	this.id = id;
   }  
}
