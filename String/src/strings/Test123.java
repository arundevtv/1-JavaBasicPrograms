package strings;

public class Test123 {

	public static void main(String[] args) {
		
		String mystring="programing language java";
		String outputstring="";
		
		for(String word:mystring.split(" "))
		{
			StringBuilder sb=new StringBuilder(word);
			outputstring=outputstring+sb.substring(0,1).toUpperCase();
			outputstring=outputstring+sb.substring(1).toLowerCase();
			outputstring=outputstring+" ";
		}
		
		System.out.println(outputstring);
		

	}

}
