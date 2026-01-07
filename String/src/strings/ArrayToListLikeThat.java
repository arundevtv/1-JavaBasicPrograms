package strings;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;


public class ArrayToListLikeThat {

	public static void main(String[] args) {


        String[] namesArray = {"Alice", "Bob", "Charlie"};
        List<String> namesList = Arrays.asList(namesArray);// array to list
        System.out.println(Arrays.toString(namesArray));//Array to string

        // Now you can get an iterator from the List
        Iterator<String> itr = namesList.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
        
        
        String myString = "Hello World";
        System.out.println(myString);

        // Convert string to char array
        char[] charArray = myString.toCharArray();
        
        	for (int i = 0; i < charArray.length; i++) {
                System.out.print("'" + charArray[i] + "'");
        		}

	}

}
