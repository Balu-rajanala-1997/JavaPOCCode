package day13;

public class StaticDemo {

	static int a=10;   // static variable 
	int b=20;  // non-static variable
	
	static void m1()  // static method
	{
		System.out.println("this is m1 static method..");
	}
	
	void m2()  // non-static method
	{
		System.out.println(a);
		System.out.println(b);
		m1();
		System.out.println("this is m2 non-static method..");
	}
	
	
	/*
	 * public static void main(String[] args) {
	 * 
	 * //System.out.println(a); // static methods //m1();
	 * 
	 * //System.out.println(b); // we cannot access because b is non-static //m2();
	 * 
	 * StaticDemo sd=new StaticDemo(); //System.out.println(sd.b); sd.m2();
	 * 
	 * 
	 * 
	 * }
	 */
}
