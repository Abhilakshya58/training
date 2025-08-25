package sample;

public record StudentExample1(int regNo,String name,int rollNo) {
	
	public int regNo() {
		return regNo;
	}
	
	public String name(){
		return name;
	}
	public int rollNo() {
		return rollNo;
	}
	

}
