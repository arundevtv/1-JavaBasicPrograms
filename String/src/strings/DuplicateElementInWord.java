package strings;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class DuplicateElementInWord {

	public static void main(String[] args) {
		
		String word="i am Geeks  for Geeks and a Geek and and";
		Set<String> output = new HashSet<>();
		List<String> output1 = new ArrayList<>();
		
		String[] wd1=word.split(" ");
		
		for(String w:word.split(" ")){
			int count=0;
				for(int i=0;i<wd1.length;i++) {
					
					if(w.equals(wd1[i])) {
						count++;
					}
				}
				
			if(count>1)
			{
				String repstring= "The word ("+ w+") repeat " +count+ " times";
					
				output.add(repstring);
				output1.add(repstring);
					
				}
						
		}
		
		
		System.out.println("----Using Set for each--------");
		for(String e:output) {
			System.out.println(e);
		}
		
		
		System.out.println("----Using List Iterator--------");
				Iterator<String> itr=output1.iterator();
				while(itr.hasNext()) {
					System.out.println(itr.next());
				}
				
				
			}
		



	}


