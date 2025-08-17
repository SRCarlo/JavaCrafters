package com.controller;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.Restrictions;

import com.model.Employee;

public class HQLCriteria_Op1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Configuration c = new Configuration();
		SessionFactory sf = c.configure().buildSessionFactory();
		Session s = sf.openSession();

		Criteria ct = s.createCriteria(Employee.class);
		
		Criterion cr = Restrictions.eq("eid", 103);

		ct.add(cr);

		Object o = ct.uniqueResult();
		System.out.println("Employee Details are : ");
		Employee e = (Employee) o;

		System.out.println("Employee Id : " + e.getEid());
		System.out.println("Employee Name : " + e.getEname());
		System.out.println("Employee Salary : " + e.getEsal());
		s.close();
		sf.close();
	}
}
