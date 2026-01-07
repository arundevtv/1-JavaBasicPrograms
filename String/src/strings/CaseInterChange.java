package strings;

public class CaseInterChange {

	public static void main(String[] args) {
		
		
		
		
		
		
		String word="HilBuRG";
		String result="";
		
		for(int i=0;i<word.length();i++)
		{
		if(Character.isUpperCase
				(word.charAt(i)))
		{
		result=result+Character.toLowerCase
				(word.charAt(i));
		}
		if(Character.isLowerCase
				(word.charAt(i)))
		{
		result=result+Character.toUpperCase
				(word.charAt(i));
		}			
		}	
		System.out.println(result);
		

	}

}
