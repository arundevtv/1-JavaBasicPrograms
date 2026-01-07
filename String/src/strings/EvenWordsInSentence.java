package strings;
import java.util.ArrayList;
import java.util.List;
public class EvenWordsInSentence {

	public static void main(String[] args) {
				
				List<String> even=new ArrayList<>();
				List<String> odd=new ArrayList<>();
				
				String word="i am Geeks for Geeks and a Geek";
				int len=word.length();
				int evencount=0;
				int oddncount=0;
				String[] nowords=word.split("\\W");
				
				int arraylength=nowords.length;
				
				for(String w:nowords) {
					if(w.length()%2==0) {
						even.add(w);
						evencount++;
					}
					else {
						odd.add(w);
						oddncount++;
					}
				}
				
				System.out.println("Ther are "+evencount+" even number of charector words");
				for(String e:even) {
					System.out.println(e);
				}
				
				System.out.println("Ther are "+oddncount+" odd number of charector words");
				for(String e:odd) {
					System.out.println(e);
				}
				
				
			
		}



	}


