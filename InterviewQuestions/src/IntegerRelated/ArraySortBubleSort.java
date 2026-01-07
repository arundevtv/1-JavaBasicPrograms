package IntegerRelated;

import java.util.Arrays;

public class ArraySortBubleSort {

	public static void main(String[] args) {
		int [] numbers= {2,3,4,1,7,5,6};
		int len=numbers.length;
		for(int i=0;i<len;i++) {
			for(int j=0;j<len-i-1;j++) {
				if(numbers[j]>numbers[j+1]) {
					int temp=numbers[j];
					numbers[j]=numbers[j+1];
					numbers[j+1]=temp;
				}
			}	
		}
		System.out.println(Arrays.toString(numbers));
	}
}
