package com.controller;

import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import com.model.Employee;

public class HQLProjection_Criterian_Op4 {

	public static void main(String[] args) {
		Configuration c = new Configuration();
		SessionFactory sf = c.configure().buildSessionFactory();
		Session s = sf.openSession();

		Criteria c1 = s.createCriteria(Employee.class);

		Criterion cr1 = Restrictions.between("esal", 10000, 15000);
		Criterion cr2 = Restrictions.like("ename", "M%");
		c1.add(cr1);
		c1.add(cr2);

		ProjectionList pList = Projections.projectionList();
		pList.add(Projections.property("eid"));
		pList.add(Projections.property("ename"));
		c1.setProjection(pList);

		List<Object[]> lst = c1.list();

		System.out.println("Employee Names and IDs whose salary is greater than 10,000 and less than 15,000:");

		for (Object[] row : lst) {
			System.out.println("ID: " + row[0] + ", Name: " + row[1]);
		}

		s.close();
		sf.close();
	}
}