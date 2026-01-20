package day8;

public class StringIsPalindromeOrNot {

	public static void main(String[] args) {
		
		String s="MADAM";
		String rev="";
		
		for (int i = s.length()-1; i >= 0; i--) {
			rev = rev + s.charAt(i);
		}
		System.out.println("Reverse string is: " +rev);
		if(rev.equalsIgnoreCase(s))
		{
			System.out.println(rev +" is Palindrome");
		}
		else {
			System.out.println(rev +" is not palindrome");
		}
		
	}

}
