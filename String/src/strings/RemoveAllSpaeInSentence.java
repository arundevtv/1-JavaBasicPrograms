package strings;

public class RemoveAllSpaeInSentence {

	public static void main(String[] args) {
        String sent="My Name   Is Arundev";
      //  String[] words=sent.split("\\s+");
        String[] words=sent.split("\\s+"); //This is good method //continues  all space consider as one.
        String output="";
        for(String w:words){
             System.out.println("word="+w);
            output=output+w;
            
        }
        
        System.out.println(output);

	}

}
