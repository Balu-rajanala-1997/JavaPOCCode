package day5;

public class ForLoopDemo {

	public static void main(String[] args) {
		
		// Example1: print numbers 1...10
		/*for (int i=1; i<=10; i++) {
			System.out.println(i);
		}
		*/
		
		// Example2: print numbers 10...1
		/*for (int i=10; i>0; i--) {
			System.out.println(i);
		}
		*/
		
		// Example3: print even numbers 1..10
		// method1
		/*for (int i=2; i<=10; i+=2) {
			System.out.println(i);
		}
		*/
		
		// method2
		/*for (int i=2; i<=10; i++) {
			if(i%2==0) {
				System.out.println(i);
			}
		}
		*/
		
		// Example4: print odd numbers 1..10
		for (int i=1; i<=10; i++) {
			if(i%2!=0) {
				System.out.println(i);
			}
		}
		
		
	}

}
