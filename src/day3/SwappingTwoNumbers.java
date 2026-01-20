package day3;

public class SwappingTwoNumbers {

	public static void main(String[] args) {
		// swapping of two numbers
		
		int a=10, b=20;
		System.out.println("Before swapping: a = " + a + ", b = " + b);
		a=a+b;
		System.out.println(a); // 30
		b=a-b;
		System.out.println(b); // 10
		a=a-b;
		System.out.println(a); // 20
		
		System.out.println("After swapping: a = " + a + ", b = " + b);
		
	}

}
