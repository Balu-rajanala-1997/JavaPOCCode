package day7;

public class NumberOfEvenAndOddNumbersInArray {

	public static void main(String[] args) {
		
		int a[]= {2,5,10,7,18,6,9,11};
		int evenCount = 0;
		int oddCount = 0;
		
		for(int x:a)
		{
			if(x%2 == 0)
			{
				evenCount++;
			}
			else 
			{
				oddCount++;
			}
		}
		System.out.println("number of Even numbers: "+evenCount);
		System.out.println("number of Odd numbers: "+oddCount);
	}

}
