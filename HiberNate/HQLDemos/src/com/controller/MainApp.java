package com.controller;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import com.model.*;

public class MainApp {
	public static void main(String[] args) {
		Configuration c = new Configuration();
		SessionFactory sf = c.configure().buildSessionFactory();
		Session s = sf.openSession();
		Transaction t = s.beginTransaction();

		Employee e1 = new Employee(103, "Naoe", 700000);
		Employee e2 = new Employee(104, "Tom", 300000);
		Employee e3 = new Employee(105, " Jelly", 500000);
		Employee e4 = new Employee(101, "Carlo", 15000);
		Employee e5 = new Employee(102, "Max", 14590);
		Employee e6 = new Employee(106, "Sera", 13478);

		s.save(e1);
		s.save(e2);
		s.save(e3);
		s.save(e4);
		s.save(e5);
		s.save(e6);
		t.commit();
		s.close();
		sf.close();

	}
}