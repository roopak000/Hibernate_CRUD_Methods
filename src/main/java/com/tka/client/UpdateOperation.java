package com.tka.client;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UpdateOperation {

	public static void main(String[] args) {
		
		Configuration config = new Configuration();

		config.configure("Mysqlhibernate.cfg.xml");

		config.addAnnotatedClass(Student.class);

		SessionFactory sessionFactory = config.buildSessionFactory();

		Session session = sessionFactory.openSession();

		Transaction tx = session.beginTransaction();

		Student s1 = new Student(12, "Tom Patil", 67);
		
		session.update(s1);
		System.out.println("Object updated successfully");
		tx.commit();
		session.close();

	}

}
