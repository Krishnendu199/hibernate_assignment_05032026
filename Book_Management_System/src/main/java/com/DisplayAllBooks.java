package com;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class DisplayAllBooks {

	public static void main(String[] args) {

		String hql = "Select b from BookInformation b";

		EntityManagerFactory emf =
				Persistence.createEntityManagerFactory("bookproperties");

		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		et.begin();

		Query q = em.createQuery(hql);

		List<BookInformation> books = q.getResultList();

		for(BookInformation b : books)
		{

			System.out.println(b.getBookId());
			System.out.println(b.getTitle());
			System.out.println(b.getAuthor());
			System.out.println(b.getPrice());
		}

		et.commit();
		em.close();
	}
}