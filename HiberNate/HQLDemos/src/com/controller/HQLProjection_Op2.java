package com.controller;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;

import com.model.Employee;

public class HQLProjection_Op2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Configuration c = new Configuration();
		SessionFactory sf = c.configure().buildSessionFactory();
		Session s = sf.openSession();

		Criteria ct = s.createCriteria(Employee.class);

		ProjectionList plist = Projections.projectionList();

		plist.add(Projections.property("eid"));
		plist.add(Projections.property("ename"));

		ct.setProjection(plist);

		List<Object> lst = ct.list();
		System.out.println("Employees Id and  Names are :");
		for (Object obj : lst) {
			Object ar[] = (Object[]) obj;
			for (Object e : ar) {
				System.out.println(e);
			}
		}
		s.close();
		sf.close();

	}

}
