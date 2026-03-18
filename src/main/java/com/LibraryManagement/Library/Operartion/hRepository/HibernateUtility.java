package com.LibraryManagement.Library.Operartion.hRepository;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtility {
	public static Session getSession(){
		Configuration con=new Configuration().configure();
		SessionFactory sf=con.buildSessionFactory();
		Session ses=sf.openSession();
		return ses;
		
	}

}
