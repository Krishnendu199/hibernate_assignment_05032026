package com;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class DeleteBookByID {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Book ID to Delete");
		int id = sc.nextInt();

		String hql = "delete from BookInformation b where b.id = :id";

		EntityManagerFactory emf =
				Persistence.createEntityManagerFactory("bookproperties");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		et.begin();

		Query q = em.createQuery(hql);
		q.setParameter("id", id);

		int res = q.executeUpdate();

		System.out.println(res + " Book Deleted");

		et.commit();
		em.close();
	}
}