package sample;

import java.util.ArrayList;
import java.util.Iterator;



public class ArrayListExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList list = new ArrayList();
		list.add(123);
		list.add("sutherland");
		list.add('c');
		list.add(56453);
		
		System.out.println(list);
		list.remove(Integer.valueOf(123));
		
		Iterator itr = list.listIterator();
		
	
		while(itr.hasNext())
		{
			
			Object obj = itr.next();
			if(obj instanceof Integer)
			{
				System.out.println(obj);
			}
			
			
		}
		
\)

	}

}
