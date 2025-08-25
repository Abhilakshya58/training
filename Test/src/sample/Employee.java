package sample;

public class Employee implements Comparable<Employee> {
	
	private int code;
	private String empName;
	private double salary;
	
	public Employee() {
		// TODO Auto-generated constructor stub
	}
	
	
	

	public Employee(int code, String empName, double salary) {

		this.code = code;
		this.empName = empName;
		this.salary = salary;
	}




	public int getCode() {
		return code;
	}




	public void setCode(int code) {
		this.code = code;
	}




	public String getEmpName() {
		return empName;
	}




	public void setEmpName(String empName) {
		this.empName = empName;
	}




	public double getSalary() {
		return salary;
	}




	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	@Override
	public int compareTo(Employee emp) {
		int diff = this.code - emp.getCode();
		return diff;
	}
	
	@Override
	public String toString() {
		  return "Employee{name='" + empName + "', salary=" + salary + "}";

	}


	


	public static void main(String[] args) {
	
		
		
		
	
		

	}

}
