package sample;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

public class StreamExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Employee> empList = new ArrayList<Employee>();
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("paa vea mudeya input: ");
		int codes = scanner.nextInt();
		
		
		
		empList.add(new Employee(100,"reactjs",101));
		empList.add(new Employee(102,"sutherland",1023));
		empList.add(new Employee(104,"java",600));
		
		
		
		List<Employee> salaryWise = empList.stream().map(employee->employee).collect(Collectors.toList());
		boolean found = false;
		
		Predicate<Employee> checkCode = emp->emp.getCode()==104;
		
		try {
			
			Employee emp = empList.stream().filter(checkCode).map(e->e).findFirst()
					.orElseThrow(()-> new EmployeeNotFoundException());
			System.out.println(emp);
					
		}
		catch(EmployeeNotFoundException ex){
			System.out.println("Error : " + ex.getMessage());
			
		}
		
		System.out.println("check karo babeyoo");
		
		Optional<Employee> empl = empList.stream().filter((emp)->emp.getCode()==104).map(employee->employee).findFirst();
		if(empl.isEmpty())
		{
			System.out.println("Employee detail not found jaake kamm karo apna");
		}
		
		else {
			System.out.println(empl);
		}

	}

}
