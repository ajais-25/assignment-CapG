package com.hibernate.JPQL;

import java.util.Scanner;

import com.hibernate.JPQL.models.Customer;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

public class App {
	static Scanner sc = new Scanner(System.in);	
	
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa-hibernate-mysql");
		EntityManager em = emf.createEntityManager();

		EntityTransaction et = em.getTransaction();

		et.begin();

		TypedQuery<Customer> query = em.createQuery("SELECT c FROM Customer c WHERE c.email = :email",
				Customer.class);
		
		System.out.println("Enter the email to fetch");
		String email = sc.next();
		
		query.setParameter("email", email);

		try {
			System.out.println(query.getSingleResult());
		} catch (Exception e) {
			e.printStackTrace();
		}

		et.commit();
	}
}
