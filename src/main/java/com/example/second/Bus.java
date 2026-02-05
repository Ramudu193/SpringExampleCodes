package com.example.second;

import org.springframework.stereotype.Component;

@Component
public class Bus {

	 int wheels = 8;
	 
	 String type = "Express";

	 public Bus() {
		super();
	 }

	 public Bus(int wheels, String type) {
		super();
		this.wheels = wheels;
		this.type = type;
	 }

	 @Override
	 public String toString() {
		return "Bus wheels=" + wheels + ", type=" + type ;
	 }
}
