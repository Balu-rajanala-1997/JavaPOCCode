package day16;

interface Shape
{
	int length=10;  // final and static 
	int width=20;  // final and static
	
	void circle();  // abstract method
	
	default void square()
	{
		System.out.println("This is square - default method....");
	}
	
	static void rectangle()
	{
		System.out.println("This is rectangle - static method");
	}
	
	
}



public class InterfaceDemo implements Shape 
{

	public void circle() 
	{
		System.out.println("This is circle - abstract method...");
	}
	
	
	void triangle()
	{
		System.out.println("This is triangle...");
	}
	
	
	public static void main(String[] args) {
		
		// Scenario 1
		InterfaceDemo idobj=new InterfaceDemo();
		idobj.circle();  // abstract
		idobj.square();  // default
		Shape.rectangle(); // static 
		
		idobj.triangle();
		
		System.out.println(Shape.length+Shape.width);
		//System.out.println(idobj.length+idobj.width);
		
		
		// Scenario 2  --  Data Abstraction
		Shape sh=new InterfaceDemo();
	
		sh.circle();
		sh.square();
		//sh.rectangle(); // cannot access
		Shape.rectangle();
		//sh.triangle(); // cannot access
		
	}

}
