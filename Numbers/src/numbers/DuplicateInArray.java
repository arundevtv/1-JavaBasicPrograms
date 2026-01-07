package numbers;

import java.util.HashSet;
import java.util.Set;

public class DuplicateInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int [] numbers= {2,3,7,1,2,7};
		Set<Integer> check=new HashSet<>();
		Set<Integer> output=new HashSet<>();	
		for(int no:numbers) {		
			if(!check.add(no)) {
				output.add(no);
			}			
		}		
		System.out.println(output);

	}

}
