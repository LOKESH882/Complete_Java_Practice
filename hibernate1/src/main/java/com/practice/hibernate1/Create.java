package com.practice.hibernate1;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class Create 
{
    public static void main( String[] args )
    {
    	Configuration config = new Configuration();
    	config.configure();
    	
    	SessionFactory fact = config.buildSessionFactory();
    	
    	Session session = fact.openSession();
    	
    	Student s = new Student(103,"Nashik","Lokesh");
    	session.saveOrUpdate(s);
    	session.close();
    	fact.close();
    }  
}
