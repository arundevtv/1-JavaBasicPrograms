package StringRelated;

import java.util.ArrayList;
import java.util.HashSet;

public class DuplicateInList {

	public static void main(String[] args) {
		ArrayList<Integer> arr=new ArrayList<>();
		arr.add(2);
		arr.add(4);
		arr.add(6);
		arr.add(2);
		arr.add(4);
		System.out.println(arr);
		int count=0;
		HashSet<Integer> checkset=new HashSet<>();
		HashSet<Integer> targetset=new HashSet<>();
		
		for(Integer num:arr) {
			if(!checkset.add(num)) {
				count=count+1;
				targetset.add(num);
			}
		}		
		System.out.println(count+" Duplicates found,Duplicate numbers:"+targetset);
	}

	

}
