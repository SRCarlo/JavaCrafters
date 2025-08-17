package com.controller;
import java.util.List;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HQLSelect_Op3 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Configuration c = new Configuration();
		SessionFactory sf = c.configure().buildSessionFactory();
		Session s = sf.openSession();
		//Select Multiple Column Data From Records......(Don't use actual table Name; use POJO Class name)......................................
		String hql = "select ename,esal from Employee";
		Query q = s.createQuery(hql);
		List<Object> lst = q.list();
		System.out.println("Employee Names and Salaries are : ");
		for (Object o : lst) {
			Object ar[] = (Object[]) o;
			for (Object e : ar) {
				System.out.println(e);
			}
		}
		System.out.println("_________________________________________________________________________________");
        //Optional Logic of ARRAY.........................................................
		System.out.println("Employee Names and Salaries are : ");
		for (Object o : lst) {
			Object ar[] = (Object[]) o;
			System.out.println(ar[0] +" ");
			System.out.println(ar[1]);
		}
		s.close();
		sf.close();
	}
}
