package day5;

public class ReverseNumber {

	public static void main(String[] args) {
		
		int num=341;
		int reversed=0;
		
		while(num != 0)
		{
			int digit = num % 10;  // Get last digit
			reversed = reversed * 10 + digit;  // Add digit to reversed number
			num = num / 10;  // Remove last digit
		}
		System.out.println("After reverse a number:" + "" + reversed);
	}

}
