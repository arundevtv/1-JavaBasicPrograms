package StringRelated;

import java.util.HashSet;

public class DuplicateCharactersInWordOrSentence {

	public static void main(String[] args) {

		String sentence = "iam supermana ton";
		char[] charArray = sentence.toCharArray();
		HashSet<Character> output = new HashSet<>();		
		for (int i = 0; i < charArray.length; i++) {
			int count = 0;
			for (int j = i + 1; j < charArray.length; j++) {

				if (charArray[i] == charArray[j] && charArray[i] != ' ') {
					count = count + 1;
				}

			}
			if (count >= 1) {
				output.add(charArray[i]);
			}
		}
		System.out.println("repeating characters are:");
		System.out.println(output);
	}

}
