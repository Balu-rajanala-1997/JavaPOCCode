package day12;

public class Test {

	int number; // instance or class variables

	void m1(int number) // local variable 
	{ 
		number = number + 10;
		System.out.println("Value in the method:"+number); 
	}
	 

	void m2(Test t) {
		t.number = t.number + 10;
		System.out.println("Value in the mathod:" + t.number);
	}

}
