package com.practice.hibernate1;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Update {

	public static void main(String[] args) {
		Configuration config = new Configuration();
		config.configure();
		
		SessionFactory fact = config.buildSessionFactory();
		Session session = fact.openSession();
		Transaction tx = session.beginTransaction();
		Student s = session.get(Student.class,3);
		s.setCity("mumbai");
		s.setName("Ishwar");
		session.saveOrUpdate(s);
		tx.commit();
		
		session.close();
		fact.close();

	}

}
