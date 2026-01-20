package day4;

/* Largest of three numbers
 * Pre-requiste: all the numbers are having different numbers
 * 
a>b && a>c -- a is largest
b>a && b>c -- b is largest
c>a && c>b -- c is largest
*/
public class LargestOf3Numbers {

	public static void main(String[] args) {
		
		int a=40, b=50, c=30;
		
		if(a>b && a>c) {
			System.out.println("a is largest");
		}
		else if(b>a && b>c){
			System.out.println("b is largest");
		}
		else {
			System.out.println("c is largest");
		}
		
	}

}
