package com.models;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class Launch {

	public static void main(String[] args) {
		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Employee.class);
		SessionFactory sf = cfg.buildSessionFactory();
		Session s = sf.openSession();
		
		// Insert
		Employee e1 = new Employee(1, "One", 100000000.0);
		Employee e2 = new Employee(2, "Two", 10000000.0);
		Employee e3 = new Employee(3, "Three", 1000000.0);
		Employee e4 = new Employee(4, "Four", 100000.0);
		Employee e5 = new Employee(5, "Five", 10000.0);
		s.save(e1);
		s.save(e2);
		s.save(e3);
		s.save(e4);
		s.save(e5);
		
		Transaction t = s.beginTransaction();
		
		// Get By Id
		Employee e = s.get(Employee.class, 1);
		System.out.println(e);
		
		// Update salary
		System.out.println("Before updating Salary: " + e.getSalary());
		
		e.setSalary(10000.0);
		
		System.out.println("After updating Salary: " + e.getSalary());
		
		// Delete Employee
		s.delete(e);
		
		t.commit();
		
		s.close();
		sf.close();
	}

}
