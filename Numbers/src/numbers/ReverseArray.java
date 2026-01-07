package numbers;

public class ReverseArray {

	public static void main(String[] args) {
	
		int[] nums= {1,2,3,4,5,6,7,8};
		int len=nums.length;
		
		
		int[] rev= new int[len];
		
		
		int k=0;
		for(int i=len-1;i>=0;i--) {
			
			
			
			rev[k]=nums[i];
			k=k+1;
			
		}
	
		System.out.println("normal order");
		for(int i=0;i<len;i++) {
		System.out.print(nums[i]);
		}
		System.out.println("");
		System.out.println("reverse order");
		for(int i=0;i<len;i++) {
		System.out.print(rev[i]);
		}
		

	}

}
