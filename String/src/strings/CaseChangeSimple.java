package strings;

public class CaseChangeSimple {

	public static void main(String[] args) {
		 String word="HilTrG";
         String output="";
        
        for(Character ch:word.toCharArray()){
            if(Character.isUpperCase(ch)){
                output=output+Character.toLowerCase(ch);
            }
            if(Character.isLowerCase(ch)){
                output=output+Character.toUpperCase(ch);
            }
        }
        System.out.println(word);
        System.out.println(output);
    

	}

}
