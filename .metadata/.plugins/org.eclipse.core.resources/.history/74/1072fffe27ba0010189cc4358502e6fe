package strings;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class StringuplicateWordsComplex {

	public static void main(String[] args) {
		String sentence="Hello..  2My dear Hello!.. Dear,";
		Map<String,Integer> frq=new HashMap();
		

		String cleanString=sentence.toLowerCase()
				.replaceAll("[^a-zA-Z0-9 ]", " ") //അക്ഷരം, സംഖ്യ, സ്പേസ് അല്ലാത്ത എല്ലാം സ്പേസായി മാറ്റും.
	            .trim();
		System.out.println(cleanString);
		String [] words=cleanString.split("\\s+");
	//ഇവിടെ “Hi”നും “How”നും ഇടയിൽ മൂന്ന് സ്പേസുകൾ ഉണ്ട്,
//		പക്ഷേ split("\\s+") അത് ഒന്നായി കണക്കാക്കും — 
//		അതായത് അധിക സ്പേസുകൾ എല്ലാം അവഗണിക്കും.
		System.out.println(Arrays.toString(words));
		
		for(String w:words) {
			frq.put(w,frq.getOrDefault(w, 0)+1);
		}
		for(Map.Entry<String, Integer> entry :frq.entrySet())
		{
		System.out.println(entry.getKey()+"->"
		+entry.getValue());
		}
		

	}

}
