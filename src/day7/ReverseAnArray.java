package day7;

public class ReverseAnArray {

	public static void main(String[] args) {
		
		int a[]= {30,10,50,25,99};
		
		/*for (int i=a.length-1; i>=0; i--) {
			System.out.println(a[i]);
		}
		*/
		
		int i=a.length-1;
		while(i>=0)
		{
			System.out.println(a[i]);
			i--;
		}
		
		
		
	}

}
