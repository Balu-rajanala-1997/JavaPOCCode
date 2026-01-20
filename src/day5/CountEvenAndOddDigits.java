package day5;

public class CountEvenAndOddDigits {

	public static void main(String[] args) {
		
		int num=234;
		int evenCount=0;
		int oddCount=0;
		
		while(num != 0)
		{
			int digit = num % 10; // extract last digit
			if(digit % 2 == 0) {
				evenCount++;
			}else {
				oddCount++;
			}
			num = num / 10; // remove last digit
		}
		
		System.out.println("Number of even digits: " + evenCount);
        System.out.println("Number of odd digits: " + oddCount);
	}

}
