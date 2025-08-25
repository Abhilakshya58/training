package sample;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<Student> list = new ArrayList<Student>();
		Scanner scanner = new Scanner(System.in);
		
		
		
		for(int i=0;i<2;i++)
		{
			
			System.out.println("Enter the regno");
			int regNo = scanner.nextInt();
			scanner.nextLine();
			System.out.println("Enter the name");
			String name = scanner.nextLine();
			System.out.println("Enter the marks1");
			int sub1 = scanner.nextInt();
			System.out.println("Enter the marks2");
			int sub2 = scanner.nextInt();
			System.out.println("Enter the marks3");
			int sub3 = scanner.nextInt();
			int marks = sub1+sub2+sub3;
			
			list.add(new Student(regNo,name,sub1,sub2,sub3,marks));
			
			
			
			
		}
		int i=1;
		
		
		for(Student st:list)
		{
			double marks = st.getMarks();
			double average = marks/3;
			
			System.out.println("student " + i + " marks: " + marks + " and avergae: " + average);
			if(marks>=40)
			{
				System.out.println("Result : Student " + i + " passed" );
			}
			i++;
		}
		
		
		

	}

}
