package sample;

import java.util.TreeSet;

public class TreeSetExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		TreeSet set = new TreeSet();
		set.add("mayank");
		set.add("arjiyan");
		set.add("satyam");
		System.out.println(set);
		
		
		TreeSet<Employee> empSet = new TreeSet<Employee>();
		empSet.add(new Employee(302,"reactjs",7000));
		empSet.add(new Employee(301,"sutehrland",1000));
		
		for(Employee emp:empSet)
		{
			System.out.println(emp.getCode() + " " + emp.getEmpName());
		}

	}

}
