package day8;

//import java.util.Arrays;

public class StringReverse {

	public static void main(String[] args) {
		// method1 - length(), charAt()
		String s="Balu";
		String rev="";
		
		for(int i=s.length()-1; i>=0; i--)
		{
			rev = rev + s.charAt(i);
		}
		System.out.println("Reverse string is: " +rev);
		
		
		// method2 - by converting string to char array
		/*String s="welcome";
		String rev="";
		
		char a[]=s.toCharArray();   // this will convert string to character type array
		System.out.print(Arrays.toString(a)+ "\n");  // [w,e,l,c,o,m,e]
	
		for(int i=a.length-1; i>=0; i--)
		{
			rev = rev + a[i];
		}
		System.out.println("Reverse string is: " + rev);
		*/
		
		// method3 - using StringBuffer
		/*StringBuffer s = new StringBuffer("welcome");
		System.out.println(s.reverse());
		*/
		
		// method4 - using StringBuilder
		/*StringBuilder s = new StringBuilder("welcome");
		System.out.println(s.reverse());
		*/
	}

}
