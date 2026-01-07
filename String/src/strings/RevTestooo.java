package strings;

public class RevTestooo {

	public static void main(String[] args) {
		String word1= "Malayalam";
		String word= word1.toLowerCase();
		String rev="";
		
		for(int i=word.length()-1;i>=0;i--) {
			rev=rev+word.charAt(i);
		}
		
		System.out.println(rev);
		
		if(word.contentEquals(rev)) {
			System.out.println("it is palindrome");
		}
		else
		{
			System.out.println("it is not palindrome");
		}
		
		

	}

}
