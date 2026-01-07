package IntegerRelated;

public class SwapNumberWithoutTEMP {

	public static void main(String[] args) {
		int a=5;
		int b=7;
		System.out.println("A="+a+" and B="+b);
	
		  a = a + b;
		  b = a - b;
		  a = a - b;
		
		System.out.println("A="+a+" and B="+b);

	}

}
