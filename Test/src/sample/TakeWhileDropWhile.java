package sample;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TakeWhileDropWhile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> nums  = Arrays.asList(1,2,3,4,5,6,7,8,9);
		
		List<Integer> take = nums.stream().takeWhile(i -> i<4).collect(Collectors.toList());
		
		System.out.println(take);
		
		List<Integer> drop = nums.stream().dropWhile(j -> j<5).collect(Collectors.toList());
		System.out.println(drop);
		

	}

}
