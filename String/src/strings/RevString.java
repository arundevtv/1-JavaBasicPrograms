package strings;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class RevString {

public static void main(String[] args) {

	
	
	
	
	
	
	
	String sent="Hello..My dear Hello!..Dear,";
	Map<String,Integer> frq=new HashMap<>();	

	String cleanString=sent.toLowerCase()
			.replaceAll("[^a-zA-Z0-9 ]", " ") 
            .trim();	
	String [] words=cleanString.split("\\s+");
	for(String w:words) {
		frq.put(w,frq.getOrDefault(w, 0)+1);
	}
	System.out.println(frq);

	
	

}


	

}
