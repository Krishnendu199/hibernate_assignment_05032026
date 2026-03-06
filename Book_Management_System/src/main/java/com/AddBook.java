package com;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class AddBook {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		EntityManagerFactory emf =
		Persistence.createEntityManagerFactory("bookproperties");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		
		BookInformation bookInformation = new BookInformation();
		System.out.println("Enter Book Title");
		bookInformation.setTitle(sc.next());
		sc.next();
		System.out.println("Enter Author Name");
		bookInformation.setAuthor(sc.next());
		System.out.println("Enter Price");
		bookInformation.setPrice(sc.nextDouble());
		System.out.println(bookInformation);
		em.persist(bookInformation);
		System.out.println("Data Inserted!!");
		et.commit();
		em.close();
	}
}
