package strings;

public class FirstLetterCapital {
	
public static void main(String[] args) {
		
	String s1="javascript is my language";
	System.out.println(s1);
	String[] words=s1.trim().split(" ");
	

	System.out.println(words.length);

//	StringBuilder sk = new StringBuilder(""); //append(), insert(), replace(), delete(), reverse(),
	String sk ="";
	for(String wr:words)
	{
	StringBuilder sb=new StringBuilder(wr);
	
	
	sk=sk+(sb.substring(0,1).toUpperCase());	
	sk=sk+(sb.substring(1).toLowerCase());
	sk=sk+(" ");
	}
	System.out.println(sk);
	}
}
