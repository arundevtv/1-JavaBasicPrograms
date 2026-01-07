package testPrograms;

public class Test2 {

	public static void main(String[] args) {
		
		int num=7;
		boolean flag = false;
		
		if(num==0||num==1) {
			flag=true;
		}
		for(int i=2;i<=num/2;i++) {
			if(num%i==0) {
				flag=true;
				break;
			}
			else {
				flag=false;
			}
		}
		
		if(flag==true) {
			System.out.println("Number is not prime");
		}
		else {
			System.out.println("Number is  prime");
		}
		
	}

}
