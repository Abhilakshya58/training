package sample;
import java.util.ArrayList;

public class ArrayListExample2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String> list = new ArrayList<String>();
		list.add("gjadfj");
		list.add("hjgfdhjf");
		for(String str:list)
		{
			if(str == "gjadfj")
			{
				list.remove(str);
				System.out.println("deletd");
			}
			System.out.println(str);
		}
		

	}

}
