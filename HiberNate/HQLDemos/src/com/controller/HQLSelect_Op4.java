package com.controller;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import com.model.Employee;

public class HQLSelect_Op4 {
	public static void main(String[] args) {
		Configuration c = new Configuration();
		SessionFactory sf = c.configure().buildSessionFactory();
		Session s = sf.openSession();
		// One Row / Record Select Operation With Setting Parameter by Index......
		// By Parameterized Query .......................
		String hql = "from Employee where eid=?";
		Query q = s.createQuery(hql);
		q.setParameter(0, 103);
		Object o = q.uniqueResult();
		Employee e = (Employee) o;
		System.out.println("Employee Id : " + e.getEid() + ".");
		System.out.println("Employee Name : " + e.getEname() + ".");
		System.out.println("Employee Salary : " + e.getEsal() + ".");
		s.close();
		sf.close();
	}
}
