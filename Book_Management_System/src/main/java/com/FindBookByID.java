package com;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class FindBookByID {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Book ID");
		int id = sc.nextInt();

		String hql = "Select b from BookInformation b where b.id = :id";

		EntityManagerFactory emf =
				Persistence.createEntityManagerFactory("bookproperties");
		EntityManager em = emf.createEntityManager();

		Query q = em.createQuery(hql);
		q.setParameter("id", id);

		BookInformation book = (BookInformation) q.getSingleResult();

		System.out.println(book);

		em.close();
	}
}