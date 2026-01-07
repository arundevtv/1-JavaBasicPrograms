package strings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;


	class ArrylistProgram{
		
		public void typeOne()
		{
			
			ArrayList<String> list=new ArrayList<String>();
			list.add("arun");
			list.add("varun");
			list.add("Shan");
			list.add("arun");
			Iterator itr=list.iterator();
			
			while(itr.hasNext()) {
				System.out.println(itr.next());
			}
		}
		
			public void typeTwo()
			{
				ArrayList<String> list=new ArrayList<String>();
				list.add("arun");
				list.add("varun");
				list.add("Shan");
				list.add("arun");
				System.out.println(list);
				
				
				//add one element to second position after "arun" [[[[[[[[[[ADD]]]]]]]]]]
				list.add(1, "Anu");
				System.out.println(" Anu added to the first position:_"+list);
				
				//remove first element[[[[[[[[[[REMOVE]]]]]]]]]]
				list.remove(0);
				System.out.println("removed 0th element:-"+list);
				//remove any purticular elemt element "Shan"
				list.remove("Shan");
				System.out.println("Shan remove from list"+list);
				
				//replace any purticular index elemt.[[[[[[[[[[REPLACE]]]]]]]]]]
				list.set(2, "rema");
				System.out.println("2nd position Name rplace with rema" +list);
				
				
				//Clear full arrray list.[[[[[[[[[[CLEAR]]]]]]]]]]
				list.clear();
				System.out.println("cleared all:-"+list);
				
			}
				
			
		}




	class LinkedlistProgram{
		
		public void typeOne()
		{
			
			LinkedList<String> list=new LinkedList<String>();
			
			list.add("Larun");
			list.add("Lvarun");
			list.add("LShan");
			list.add("Larun");
			Iterator itr=list.iterator();
			
			while(itr.hasNext()) {
				System.out.println(itr.next());
			}
				
		}
		
		public void tyeTwo() {
			LinkedList<String> ls=new LinkedList<String>();
			ls.add("LSalman");
			ls.add("LMohamed");
			ls.add(1, "LOmana");
			System.out.println("Omana added to 1th position:-"+ls);//Omana added to 1th position
			ls.addFirst("Lfirst");
			System.out.println("LFirst added to first position:-"+ls);//LFirst added to first position
			ls.addLast("LiamLast");//if we want to add last this is recomending.
			System.out.println("LiamLast added to Last position:-"+ls);//LiamLast added to Last position
			ls.add("iam also Last");
			System.out.println("Normal add is also last:-"+ls);
			ls.add("LSalman");
			System.out.println("Duplicate is allowed:-"+ls);
			ls.add(2, "ThirdName");
			System.out.println("ThirdName added to third:-"+ls);
			ls.remove();
			System.out.println("remove begening element:-"+ls);
			//ls.removeFirst();
			//ls.removeLast();
			//ls.remove("ThirdName");
			
		}
		

	}






	public class ArrayListLinkedList {


		public static void main(String[] args) {
			// Array list
			ArrylistProgram arp=new ArrylistProgram();
			
//		arp.typeOne();
//		arp.typeTwo();
			
			LinkedlistProgram obj=new LinkedlistProgram();
//			obj.typeOne();
			obj.tyeTwo();
			
		}
				
				
	}







