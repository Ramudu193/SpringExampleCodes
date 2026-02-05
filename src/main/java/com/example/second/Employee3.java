package com.example.second;

import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Employee3 {

    @Value("${employee.id}")
    int id;

    @Value("${employee.name}")
    String name;

    @Value("${employee.salary}")
    int salary;

    @Autowired
    Department3 dept;
    
    public Employee3() {
    	
    }
    
	public Employee3(int id, String name, int salary, Department3 dept) {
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

	public Department3 getDept() {
		return dept;
	}

	public void setDept(Department3 dept) {
		this.dept = dept;
	}

	@Override
	public String toString() {
		return "Employee3 [id=" + id + ", name=" + name + ", salary=" + salary + ", dept=" + dept + "]";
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
		Employee3 other = (Employee3) obj;
		return Objects.equals(dept, other.dept) && id == other.id && Objects.equals(name, other.name)
				&& salary == other.salary;
	}
}
