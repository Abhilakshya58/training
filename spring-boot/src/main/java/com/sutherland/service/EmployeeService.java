package com.sutherland.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.sutherland.beans.Employee;


@Service
public class EmployeeService {
	
	static List<Employee> empList;
	
	static {
		empList = Arrays.asList(new Employee(100,"reactjs",101),
	new Employee(102,"sutherland",1023),
		new Employee(104,"java",600));
	}
	
	public List<Employee> getEmployeeList(){
		return empList;
	}

}
