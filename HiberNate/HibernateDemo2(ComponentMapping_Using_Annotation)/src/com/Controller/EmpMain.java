package com.Controller;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.Model.Address;
import com.Model.Employee;

public class EmpMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Configuration c = new Configuration();
		SessionFactory sf = c.configure().buildSessionFactory();
		Session s = sf.openSession();
		Transaction t = s.beginTransaction();

		Employee e1 = new Employee(2, "Joy", 10090, new Address(02, "Auto", "CampusArea", "Mumbai"));
		Employee e2 = new Employee(3, "Tom", 10090, new Address(03, "Gold", "UniversityArea", "Pune"));
		Employee e3 = new Employee(4, "Carlo", 10090, new Address(04, "Era", "SchoolArea", "Kohlapur"));
		
		s.save(e1);
		s.save(e2);
		s.save(e3);
		t.commit();
		s.close();
		sf.close();

	}

}
