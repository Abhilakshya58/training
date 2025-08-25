package sample;

import java.util.Scanner;

public class CheckDaysInMonth {
	
	 public int getDaysInMonth(Month month) {
	        switch (month) {
	            case JANUARY: case MARCH: case MAY: case JULY:
	            case AUGUST: case OCTOBER: case DECEMBER:
	                return 31;
	            case APRIL: case JUNE: case SEPTEMBER: case NOVEMBER:
	                return 30;
	            case FEBRUARY:
	                return 28;
	            default:
	                return 0;
	        }
	    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CheckDaysInMonth check = new CheckDaysInMonth();
		
		
		System.out.println("Enter the month name: ");
		
		 Scanner scanner = new Scanner(System.in);
		 
		 String input = scanner.nextLine().toUpperCase() ;
		 
		 try {
	            Month month = Month.valueOf(input);
	            int days = check.getDaysInMonth(month);
	            System.out.println("Number of days in " + month + " is: " + days);
	            
	            System.out.println("Program output successfully.");
	            
	        } catch (InvalidMonthException e) {
	            System.out.println("Program output successfully.");

	        	 System.out.println("Invalid Month: " +e.getMessage());
	        }
		 
	}

}
