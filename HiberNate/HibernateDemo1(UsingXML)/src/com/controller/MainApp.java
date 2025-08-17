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

		Employee e1 = new Employee(102, "Joker", 200000);

		s.save(e1);
		t.commit();
		s.close();
		sf.close();

	}
}