package com.Controller;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.Model.Emp;

public class EmpMAIN {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Configuration c = new Configuration();
		SessionFactory sf = c.configure().buildSessionFactory();
		Session s = sf.openSession();
		Transaction t = s.beginTransaction();

		Emp e1 = new Emp(103, "sql", 400000);

		s.save(e1);
		t.commit();
		s.close();
		sf.close();
	}

}
