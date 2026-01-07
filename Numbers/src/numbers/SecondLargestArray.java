package numbers;

public class SecondLargestArray {

	public static void main(String[] args) {

		
		
		
		
		int[] num = { 5,5, 1, 3 };
		int first = 0;
		int second = 0;
		for (int n : num) {
			if (n > first) {
				second = first;
				first = n;
			} else if (n > second && n < first) {
				second = n;
			}}
		System.out.println("Second largest number is: "
				+ "" + second);
	}

}
