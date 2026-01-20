package day12;

public class CallByReference {

	public static void main(String[] args) {
		
		Test test=new Test();
		test.number=100; // call by reference
		
		System.out.println("Value before mathod:"+test.number);
		
		test.m2(test);
		
		System.out.println("Value After mathod:"+test.number);
		
	}

}
