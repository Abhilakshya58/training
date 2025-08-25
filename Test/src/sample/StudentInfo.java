package sample;

public class StudentInfo {
	
	
	
	
	
	public static void main(String[] args)
	{
		StudentExample1 s = new StudentExample1(11,"mayank",1);
		int regNo = s.regNo();
		String name = s.name();
		int rollNo = s.rollNo();
		System.out.println(regNo + " " + name + " " + rollNo );
	}

	
}
