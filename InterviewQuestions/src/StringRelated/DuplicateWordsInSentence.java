package StringRelated;

import java.util.HashSet;

public class DuplicateWordsInSentence {

	public static void main(String[] args) {

		String sentence = "iam happy very very happy";
		String[] words = sentence.trim().split(" ");
		HashSet<String> output = new HashSet<>();

		for (int i = 0; i < words.length; i++) {
			int count = 0;
			for (int j = i + 1; j < words.length; j++) {

				if (words[i].equals(words[j])) {
					count = count + 1;
				}
			}
			if (count >= 1) {
				output.add(words[i]);

			}
		}

		System.out.println("Repeating words in this sentance :");
		System.out.println(output);
	}

}
