package com.acc.model;

public class Employee {
	int id;
	int age;
	String fname;
	String lname;
	float salary;
	
	
	
	public Employee(int id, int age, String fname, String lname, float salary) {
		super();
		this.id = id;
		this.age = age;
		this.fname = fname;
		this.lname = lname;
		this.salary = salary;
	}
	
	@Override
	public String toString() {
		return "Employee [id=" + id + ", age=" + age + ", fname=" + fname + ", lname=" + lname + ", salary=" + salary
				+ "]";
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getFname() {
		return fname;
	}
	public void setFname(String fname) {
		this.fname = fname;
	}
	public String getLname() {
		return lname;
	}
	public void setLname(String lname) {
		this.lname = lname;
	}
	public float getSalary() {
		return salary;
	}
	public void setSalary(float salary) {
		this.salary = salary;
	}
	
}
