package StringRelated;

public class ReverseString {

	public static void main(String[] args) {
		String sentence="iam good";
		String output="";
		
		for(int i=sentence.length()-1;i>=0;i--) {
			output=output+sentence.charAt(i);
		}		
		System.out.println(output);
	}

}
