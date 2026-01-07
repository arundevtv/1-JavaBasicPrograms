package numbers;

public class FibnaciSeries {
	public static void main(String[] args) {
		
		
		int n1=0;
		int n2=1;	
		int num=10;
		System.out.println(n1);
		System.out.println(n2);
		
		for(int i=2;i<=num;i++)
		{
			int n3=n1+n2;
			System.out.println(n3);
			n1=n2;
			n2=n3;	
			
		}
	}
	

}
