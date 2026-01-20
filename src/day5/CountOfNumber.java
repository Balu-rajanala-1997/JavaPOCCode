package day5;

public class CountOfNumber {

	public static void main(String[] args) {
		
		int num=123;
		int count=0;
		
		if(num == 0)
		{
			count = 1;
		}else {
			while(num != 0)
			{
				num = num / 10;
				count++;
			}
		}
		System.out.println("number of counts:" + count);
		
	}

}
