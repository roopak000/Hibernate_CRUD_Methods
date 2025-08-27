package com.tka.client;

import java.io.Serializable;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class InsertOperation {

	public static void main(String[] args) {

		Configuration config = new Configuration();

		config.configure("Mysqlhibernate.cfg.xml");

		config.addAnnotatedClass(Student.class);

		SessionFactory sessionFactory = config.buildSessionFactory();

		Session session = sessionFactory.openSession();

		Transaction tx = session.beginTransaction();

		Student s1 = new Student(12, "Tom", 67);
		
		Serializable save = session.save(s1);
		System.out.println("Student object inserted successfully " +save);
		tx.commit();
		session.close();

	}

}
