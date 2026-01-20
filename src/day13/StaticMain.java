package day13;

public class StaticMain {

	public static void main(String[] args) {
		
		System.out.println(StaticDemo.a);  // static methods
		StaticDemo.m1();
		
		//System.out.println(b);   // we cannot access because b is non-static
		//m2(); 
		
		StaticDemo sd=new StaticDemo();
		System.out.println(sd.b);
		sd.m2();
		
		
		
	}


}
