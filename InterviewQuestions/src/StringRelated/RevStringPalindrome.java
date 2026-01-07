package StringRelated;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class RevStringPalindrome {

	public static void main(String[] args) {
		String sentence="Malayalam is good";
		
		Map<Character,Integer>charnum=new LinkedHashMap<>();
		
		for(Character ch:sentence.toCharArray()) {
			
			charnum.put(ch, charnum.getOrDefault(ch, 0)+1);
			
		}
		
		for(Map.Entry<Character,Integer> entry:charnum.entrySet()) {
			
//			System.out.println(entry.getKey()+"="+entry.getValue());
			if(entry.getValue()>1) {
				System.out.println("The first repeating character is :"+entry.getKey());
				break;
			}
			
		}

	}

	
}
