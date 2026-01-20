package day7;

public class MaxAndMinNumberInArray {

	public static void main(String[] args) {
		
		int a[]= {100,300,250,800,50,3000};
		
		int max = a[0];  // 100
		
		
		for(int i=1; i<a.length; i++)
		{
			if(a[i]>max) 
			{
				max = a[i]; 
			}
		}
		
		System.out.println("Maximum number in array is:"+ max);
		
		
		int b[]= {50,100,40,20,60,5};
		int min=b[0]; // 50
		
		
		for (int i=1; i<b.length; i++) {
			if(b[i]<min)
			{
				min=b[i];
			}
		}
		
		System.out.println("Minimum number in array is:"+ min);
	}

}
