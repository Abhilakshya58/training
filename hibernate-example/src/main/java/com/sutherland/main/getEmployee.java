package com.sutherland.main;

import java.util.List;

import javax.persistence.TypedQuery;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.sutherland.entity.Employee;

public class getEmployee {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
Configuration config = new Configuration();
		
		config.configure("hibernate.cfg.xml");
		SessionFactory factory = config.buildSessionFactory();
		Session session = factory.openSession();
		
		Transaction tran = session.beginTransaction();
		
		Employee empl = session.get(Employee.class, 123);
		
		TypedQuery<Employee> qry = session.createQuery("from Employee");
		List<Employee> empList = qry.getResultList();
		
		for(Employee emp:empList)
			System.out.println(emp);
		
		session.close();
		factory.close();
		
	}

}
