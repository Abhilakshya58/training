package sample;

public non-sealed class Rectangle extends Shape {
	
	Rectangle(int l,int b)
	{
		length = l;
		breadth = b;
	}
	
	@Override 
	public void calculate() {
		System.out.println("The area is : " + (length*breadth));
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Rectangle r = new Rectangle(10,20);
		r.calculate();

	}

}
