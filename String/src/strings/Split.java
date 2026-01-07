package strings;

import java.util.Iterator;

public class Split {
	public static void main(String[] args) {
		
		String word="Java Maven TestNg";		
		String reveachword=" ";		
		String[] words=word.split(" ");
				
		System.out.println(words.length);
		
		for(String a:words)
		{
			System.out.println(a);
			
		//	String[] rd=a.split("(?!^)");
		//	for(String b:rd) {		
		//		System.out.println(b);
		//	}
			
			
			char[] wd=a.toCharArray();
			
			for(char e:wd)
			{
				System.out.println(e);
			}
				
		}
	}

}
