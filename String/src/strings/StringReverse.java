package strings;

public class StringReverse {

	public static void main(String[] args) {
		
		String s="hello are you there";
		char[] strArray = s.toCharArray();
		System.out.println(strArray);	
		int length=s.length();
		for(int i=length-1;i>=0;i--) {
			System.out.print(strArray[i]);
		}
	}

}
