package com.controller;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.model.Employee;

public class HQLSelect_Op6 {
	public static void main(String[] args) {

		Configuration c = new Configuration();
		SessionFactory sf = c.configure().buildSessionFactory();
		Session s = sf.openSession();
		
		// Parameter Binding In Hibernate , Use Java Variable Name in HQL
		// By Name(Label) Parameter
		String hql = "From Employee where ename =:name";
		Query q = s.createQuery(hql);
		q.setParameter("name", "Jelly");
		Object o = q.uniqueResult();

		Employee e = (Employee) o;
		System.out.println("Employee No. : " + e.getEid() + ".");
		System.out.println("Employee Name : " + e.getEname() + ".");
		System.out.println("Employee Salary : " + e.getEsal() + ".");
		s.close();
		sf.close();

	}

}