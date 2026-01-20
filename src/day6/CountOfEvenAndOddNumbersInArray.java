package day6;

public class CountOfEvenAndOddNumbersInArray {

	public static void main(String[] args) {
		
		int a[]= {10,20,30,7};
		int evenCount=0;
		int oddCount=0;
		// approach1
		/*for(int i=0; i<a.length; i++)
		{
			if(a[i]%2 == 0)
			{
				evenCount++;
			}else {
				oddCount++;
			}
		}
		
		System.out.println("Even Count is: " +evenCount);
		System.out.println("Odd Count is: " +oddCount);
		*/
		
		// Approach2
		for(int x:a)
		{
			if(x%2 == 0) 
			{
				evenCount++;
			}
			else {
				oddCount++;
			}
		}
		System.out.println("Even Count is: " +evenCount);
		System.out.println("Odd Count is: " +oddCount);
			
	}

}
