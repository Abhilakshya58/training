package com.sutherland.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.sutherland.entity.Employee;

public class EmployeeApp {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Configuration config = new Configuration();
		
		config.configure("hibernate.cfg.xml");
		SessionFactory factory = config.buildSessionFactory();
		Session session = factory.openSession();
		
		Transaction tran = session.beginTransaction();
		Employee empl = new Employee();
		
		empl.setEmpId(123);
		empl.setEmpName("fobiyaa");
		empl.setSalary(10);
		
		empl.setEmpId(1234);
		empl.setEmpName("fobiyaa");
		empl.setSalary(100);
		
		
		session.save(empl);
		tran.commit();
		session.close();
		factory.close();
		
		

	}

}
