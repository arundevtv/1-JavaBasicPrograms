package numbers;

import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Second3rdLargestCollection {

	public static void main(String[] args) {
		
		
		
		
		
		
		
		int[] numbers = { 3,5,1,9,4,8,5,9};
		Set<Integer>num=new TreeSet<Integer>();
		for (Integer n : numbers) {
			num.add(n);
		}
		int len = num.size();
		List<Integer>out=new LinkedList<>(num);
		System.out.println("The second largest "
				+ "number=" + out.get(len - 3));

	}

}
