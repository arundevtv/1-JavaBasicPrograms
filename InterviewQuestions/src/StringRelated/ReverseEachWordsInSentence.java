package StringRelated;

public class ReverseEachWordsInSentence {

	public static void main(String[] args) {
		String sentence = "Iam great";
		String output = "";
		String[] words = sentence.trim().split(" ");

		for (String word : words) {
			String revword = "";
			for (int i = word.length() - 1; i >= 0; i--) {
				revword = revword + word.charAt(i);
			}
			output = output + revword + " ";
		}

		System.out.println(output);

	}

}