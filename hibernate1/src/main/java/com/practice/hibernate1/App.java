package com.practice.hibernate1;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	Configuration config = new Configuration();
    	config.configure();
    	
    	SessionFactory factory = config.buildSessionFactory();
    	
    	Session session = factory.openSession();
    	Transaction tx = session.beginTransaction();
    	
    	Student s = new Student(3,"Ishwar","Mumbai");
    	session.save(s);
    	tx.commit();
    	
    	session.close();
    	factory.close();
    }  
}
