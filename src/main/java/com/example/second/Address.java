package com.example.second;

import org.springframework.stereotype.Component;

@Component
public class Address {

	 int houseNo = 3423;
	 
	 String street = "BTM Layout";
	 
	 String state = "Karnataka";

	 public Address() {
		super();
	 }

	 public Address(int houseNo, String street, String state) {
		super();
		this.houseNo = houseNo;
		this.street = street;
		this.state = state;
	 }

	 public int getHouseNo() {
		 return houseNo;
	 }

	 public void setHouseNo(int houseNo) {
		 this.houseNo = houseNo;
	 }

	 public String getStreet() {
		 return street;
	 }

	 public void setStreet(String street) {
		 this.street = street;
	 }

	 public String getState() {
		 return state;
	 }

	 public void setState(String state) {
		 this.state = state;
	 }

	 @Override
	 public String toString() {
		return "[houseNo=" + houseNo + ", street=" + street + ", state=" + state + "]";
	 }
	 
}
