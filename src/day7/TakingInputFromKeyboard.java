package day7;

import java.util.Scanner;

public class TakingInputFromKeyboard {

	public static void main(String[] args) {
		
		//int a=10; // hard coded
		
		Scanner sc = new Scanner(System.in);
		// Integer
		/*System.out.println("Enter a number:");
		int a = sc.nextInt();
		
		System.out.println("Given value of a is:" +a);
		*/
		 
		// Decimal
		/*System.out.println("Enter a decimal number:");
		double num = sc.nextDouble();
		System.out.println("Given decimal number is:"+num);
		*/
		
		// String
		/*System.out.println("Enter your name:");
		String name = sc.next();  // pre-defined methods
		System.out.println("Your name is:"+name);
		*/
		
		// boolean
		System.out.println("The Condition is:");
		boolean bo = sc.nextBoolean();  // pre-defined method
		System.out.println("Your condition is:"+bo);	

	}

}
