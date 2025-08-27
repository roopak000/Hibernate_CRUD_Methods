package com.tka.client;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class SaveorUpdateOperation {

	public static void main(String[] args) {
		
		
		Configuration config = new Configuration();

		config.configure("Mysqlhibernate.cfg.xml");

		config.addAnnotatedClass(Student.class);

		SessionFactory sessionFactory = config.buildSessionFactory();

		Session session = sessionFactory.openSession();

		Transaction tx = session.beginTransaction();

		Student s1 = new Student(102, "Harry", 67);
		
		session.saveOrUpdate(s1);
		System.out.println("Object updated successfully");
		tx.commit();
		session.close();

	}

}
