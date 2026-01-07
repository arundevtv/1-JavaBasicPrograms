package StringRelated;

public class VowelsInASentence {

	public static void main(String[] args) {
		String sentence="iam ok";
		String lowecase=sentence.toLowerCase();
		char [] characters=lowecase.toCharArray();
		int count=0;
		for(int i=0;i<characters.length-1;i++) {
			
			if(	characters[i]=='a'|| 
				characters[i]=='e'||
				characters[i]=='i'||
				characters[i]=='o'||
				characters[i]=='u'	) {
				
				count=count+1;
				
			}
			
		}
		
		System.out.println("number of Vowels in this sentence is="+count);

	}

}
