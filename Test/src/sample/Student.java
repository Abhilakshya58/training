package sample;

public class Student {
	
	private int regNo;
	private String studentName;
	private int sub1;
	private int sub2;
	private int sub3;
	private int marks;
	public Student() {
		// TODO Auto-generated constructor stub
	}
	
	
	

	public Student(int regNo, String studentName, int sub1, int sub2, int sub3, int marks) {
	
		this.regNo = regNo;
		this.studentName = studentName;
		this.sub1 = sub1;
		this.sub2 = sub2;
		this.sub3 = sub3;
		this.marks = marks;
	}
	
	




	public int getRegNo() {
		return regNo;
	}




	public void setRegNo(int regNo) {
		this.regNo = regNo;
	}




	public String getStudentName() {
		return studentName;
	}




	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}




	public int getSub1() {
		return sub1;
	}




	public void setSub1(int sub1) {
		this.sub1 = sub1;
	}




	public int getSub2() {
		return sub2;
	}




	public void setSub2(int sub2) {
		this.sub2 = sub2;
	}




	public int getSub3() {
		return sub3;
	}




	public void setSub3(int sub3) {
		this.sub3 = sub3;
	}




	public int getMarks() {
		return marks;
	}




	public void setMarks(int marks) {
		this.marks = marks;
	}




	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		

	}

}
