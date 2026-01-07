package numbers;

import java.util.Arrays;

public class ArraySort {


public static void main(String[] args) {
	
	int [] numbers= {3,5,2,7};
	System.out.println("Unsorted Array ");
	System.out.println(Arrays.toString(numbers));
	int len=numbers.length;	
	for(int i=0;i<len;i++)
	{
	for(int j=0;j<len-i-1;j++) 
		{	
		if(numbers[j]>numbers[j+1])
			{
			int temp=numbers[j+1];
			numbers[j+1]=numbers[j];
			numbers[j]=temp;					
			}}}
	System.out.println("Sorted Array ");
	System.out.println(Arrays.toString(numbers));
	}
		
	}


