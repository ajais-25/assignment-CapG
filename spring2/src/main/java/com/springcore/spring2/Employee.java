package com.springcore.spring2;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Employee {

	@Value("100")
	private int id;
	
	@Value("Akshat Jaiswal")
	private String name;
	
	@Value("one@gmail.com")
	private String email;
	
	@Value("10000000")
	private double salary;

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", email=" + email + ", salary=" + salary + "]";
	}

}
