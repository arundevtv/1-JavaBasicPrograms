package numbers;

import java.util.Scanner;

public class PrimeOrNot {

	public static void main(String[] args) {

			System.out.println("Enter the number you want to check:");
			Scanner sc=new Scanner(System.in);
			int num=sc.nextInt();
			int flag=0;
			for(int i=1;i<=num;i++)
			{
				if(num%i==0) {
					flag=flag+1;	
				}
			}
			if(flag>2) {
				System.out.println("is not prime number");
			}
			else {
				System.out.println("is  prime number");
			}
			sc.close();

			}

}
