package strings;

import java.util.ArrayList;
import java.util.HashSet;

public class VowelsInString {

	public static void main(String[] args) {
		
		
		String word="love marryo";
		
		int len=word.length();
		
		ArrayList<Character> output=new ArrayList<>();
		int count=0;

		
		
		for(int i=0;i<=len-1;i++) {
			
	if((word.charAt(i)=='a')||
			(word.charAt(i)=='e')||
			(word.charAt(i)=='i')||
			(word.charAt(i)=='o')||
			(word.charAt(i)=='u')) {
		output.add(word.charAt(i));
		count=count+1;
	}
		
				
			}
		
		System.out.println("There are "+count+" vowels. tahat are- " +output);
		
		}

	}


