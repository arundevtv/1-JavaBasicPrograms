package StringRelated;

public class FirstLetterCapitalWordsInSentence {

	public static void main(String[] args) {
		String sentence="iam now ready for test";
		String output="";
		String [] words=sentence.trim().split(" ");
		for(String word:words)
		{
			output=output+word.substring(0,1).toUpperCase()+word.substring(1).toLowerCase()+" ";
		}
			System.out.println(output);
	}

}
