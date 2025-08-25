package sample;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class HashMapExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Map<String,Integer> data = new HashMap<String,Integer>();
		data.put("Mayank", 100);
		data.put("Arjiyan", 101);
		data.put("Fobiyaa", 102);
		System.out.println(data);
		System.out.println(data.get("Mayank"));
		
		
		Set<Entry<String,Integer>> set = data.entrySet();
		Iterator<Entry<String, Integer>> itr = set.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}

	}

}
