package strings;

public class RevEachWorld {
	
	public static void main(String[] args) {
		String sentence="Are you ready";

		String reverse_sentence="";
		
		String [] word=sentence.split(" ");
		
		for( String m:word) {
			
			char [] let=m.toCharArray();
			
			String revword="";
			
			for(int i=let.length-1;i>=0;i--)
			{	
				 revword=revword+let[i];
			}
			reverse_sentence=reverse_sentence+revword+ " ";
		}
		System.out.println(reverse_sentence);
	}

}
