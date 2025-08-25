package sample;

import java.util.ArrayList;
import java.util.Collections;

public class EmploeeList {
	
	public static void main(String[] args)
	{
		ArrayList<Employee> empList = new ArrayList<Employee>();
		
		
		
		empList.add(new Employee(100,"reactjs",101));
		empList.add(new Employee(102,"sutherland",1023));
		empList.add(new Employee(104,"java",600));
		
		Collections.sort(empList);

		
		
		for(Employee emp:empList)
		{
			System.out.println(emp);
		}
		
		Collections.sort(empList,(emp1,emp2)->{
			return emp1.getEmpName().compareTo(emp2.getEmpName());
		});
		
		for(Employee emp:empList)
		{
			System.out.println(emp);
		} 
		
		Collections.sort(empList, (emp1, emp2) -> {
		    return (int)(emp2.getSalary() - emp1.getSalary());
		});
		
		for(Employee emp:empList) {
			System.out.println(emp);
		}
		
	}
	
	

}
