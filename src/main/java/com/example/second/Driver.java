package com.example.second;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Driver {
  
	int id = 123;
	
	String name = "shyam";
	
	Bus bus;

	public Driver() {
		super();
	}

	 @Autowired
	public Driver(Bus bus) {
		super();
		this.bus = bus;
	}


	public Driver(int id, String name, Bus bus) {
		super();
		this.id = id;
		this.name = name;
		this.bus = bus;
	}

	@Override
	public String toString() {
		return "Driver [id=" + id + ", name=" + name + ", bus=" + bus + "]";
	}
	
	
}
