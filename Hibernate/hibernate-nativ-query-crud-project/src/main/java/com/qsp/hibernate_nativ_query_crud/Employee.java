package com.qsp.hibernate_nativ_query_crud;
// ctrl + shift + O remove all unused import 
import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Employee {
	@Id
	
	private int empid;
	private String name;
	private Double salary;
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Double getSalary() {
		return salary;
	}
	public void setSalary(Double salary) {
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Employee [empid=" + empid + ", name=" + name + ", salary=" + salary + "]";
	}
	
	
	
	

}
