package numbers;

public class RevNumber {
	
public static void main(String[] args) {
	
		
		String num="121";
		
		int len=num.length();
		
		int m=Integer.parseInt(num);
		int h=m;
		int rev=0;
	
		for(int i=1;i<=len;i++)
		{
		int l=m%10;
		rev=rev*10+l;
		m=m/10;
		}
		System.out.println(rev);
		
		if(h==rev) {
			System.out.println("palindrome");
		}
		else
		{
			System.out.println("not palindrome");
		}
		
		
		
		}
		

}
