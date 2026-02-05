package com.example.second;

import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;



@Component
public class Employee2 {
     
	int id;
	
	String name;
	
	int salary;
	
	Department2 dept;

	
   @Autowired
	public void setEmployeeId(@Value("${employee.id}")int id) {
		this.id = id;
	}
   
   @Autowired
   public void setEmployeeName(@Value("${employee.name}") String name) {
   this.name = name;
   }
   
   @Autowired
   public void setEmployeesalary(@Value("${employee.salary}") int salary) {
	   this.salary = salary;
   }
   
   @Autowired
   public void setEmployeeDepartment(Department2 dept) {
	   this.dept = dept;
   }
   
   @PostConstruct
  public void init() {
	   System.out.println("Yearly salary = "+salary*12);
	   System.out.println("Department = "+dept); //Not Null
   }
   
	public Employee2() {
		super();
	}

	public Employee2(int id, String name, int salary, Department2 dept) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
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

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	public Department2 getDept() {
		return dept;
	}

	public void setDept(Department2 dept) {
		this.dept = dept;
	}

	@Override
	public String toString() {
		return "Employee2 [id=" + id + ", name=" + name + ", salary=" + salary + ", dept=" + dept + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(dept, id, name, salary);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee2 other = (Employee2) obj;
		return Objects.equals(dept, other.dept) && id == other.id && Objects.equals(name, other.name)
				&& salary == other.salary;
	}
	
	
}
