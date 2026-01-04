package com.practice.hibernate1;

import org.hibernate.cfg.Configuration;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class Read {

	public static void main(String[] args) {
		Configuration config = new Configuration();
		config.configure();
		config.addAnnotatedClass(Student.class);
		
		SessionFactory fact = config.buildSessionFactory();
		
		Session session = fact.openSession();
		
		Student s = session.get(Student.class, 3);
		
		if(s!=null) {
			System.out.println("Student Name : "+s.getName());
			System.out.println("Student Found...");
			
		}else {
			System.out.println("Student Not Found...");
		}
		session.close();
		fact.close();

	}

}
