package day7;

public class HoManyTimesNumberRepeatedInArray {

	public static void main(String[] args) {
		
		int a[]= {10,20,10,40,10};
		int num = 20;
		int count = 0;
		
		for(int x:a)
		{
			if(x == num)
			{
				count++;
			}
		}
		System.out.println("number of times repeated: "+count);
	}

}
