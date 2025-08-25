package core;

public class Student {
	
	private int regNo;
	private String stdName;
	public int getRegNo() {
		return regNo;
	}
	public Student(int regNo, String stdName) {
		super();
		this.regNo = regNo;
		this.stdName = stdName;
	}
	public void setRegNo(int regNo) {
		this.regNo = regNo;
	}
	public String getStdName() {
		return stdName;
	}
	public void setStdName(String stdName) {
		this.stdName = stdName;
	}

}
