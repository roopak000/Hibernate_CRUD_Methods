package com.tka.client;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class GetOperation {

	public static void main(String[] args) {
		
		Configuration config = new Configuration();
		
		config.configure("Mysqlhibernate.cfg.xml");
		
		config.addAnnotatedClass(Student.class);
		
		SessionFactory sessionFactory = config.buildSessionFactory();
		
		Session session = sessionFactory.openSession();
		
		Transaction tx = session.beginTransaction();
		
		Student studentObject = session.get(Student.class, 102);
		
		if(studentObject != null) {
			System.out.println(studentObject);
		} else {
			System.out.println("This object is not present in Table");
		}
		
		tx.commit();
		session.close();

	}

}
