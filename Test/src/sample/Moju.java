package sample;

public class Moju {
	
	public static void main(String[] args) {
		String week = "wed";
		String msg = switch(week) {
		case "mon" -> {yield "working day";}
		default -> throw new RuntimeException("not a valid week");
		};
		
		System.out.println(msg);
	}

}
