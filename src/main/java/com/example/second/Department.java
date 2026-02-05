package com.example.second;

import org.springframework.stereotype.Component;

@Component
public class Department {
   int id = 2;
   String name = "Mechanical";
   
   public Department() {
	super();
   }
   
   public Department(int id, String name) {
	super();
	this.id = id;
	this.name = name;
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
}
