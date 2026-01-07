package helloworld;

class GrandParent{
	int number=1;
	protected String Myname="null";
	void display()
	{
		System.out.println(number);
	}
	
}
//-----------------------
class Parent1 extends GrandParent{
	int number=10;
	
	void display()
	{
		System.out.println(number);
		super.display();
	}
}
//-----------------------
class Parent2 extends GrandParent{
	int number=100;
	
	void display()
	{
		System.out.println(number);
		super.display();
	}
	
}
//-----------------------




public class Base {

	public static void main(String[] args) {
		
		Parent1 obj1=new Parent1();
		System.out.println(obj1.Myname);
		obj1.Myname="Anu";
		System.out.println(obj1.Myname);
		
		Parent2 obj2=new Parent2();
		System.out.println(obj2.Myname);

	}

}





