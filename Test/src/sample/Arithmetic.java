package sample;

public interface Arithmetic {
	
		
	public static void main(String[] args) {
		Demo ath = (x,y) ->{
			System.out.println("resukt");
			return x+y;
		};
		
		 int result = ath.add(10, 5);
	       System.out.println("The sum is: " + result);
	}

}
