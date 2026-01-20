package day6;

public class TwoDimensionalArray {

	public static void main(String[] args) {
		
		// declaration
		// Approach1
		/*int a[][]=new int[3][2]; // declaration
		
		a[0][0]=100;
		a[0][1]=200;
		
		a[1][0]=300;
		a[1][1]=400;
		
		a[2][0]=500;
		a[2][1]=600;
		*/
		
		// Approach2 : // declaration and adding values into array
		int a[][]= { {100,200},
				     {300,400},
				     {500,600}
				   }; 

		// find size of an array
		System.out.println(a.length); // returns number of rows
		System.out.println(a[0].length); // returns number of columns in specific row
		
		// read single value from an array
		//System.out.println(a[1][1]);
		
		// reading data from 2d array
		/*for(int i=0; i<a.length; i++) 
		{
			for(int j=0; j<a[i].length; j++) {
				System.out.println(a[i][j]+ "   ");
			}
			System.out.println();
		}
		*/ 
		
		// Enhanced for loop / for..each loop
		for(int arr[]:a)
		{
			for(int x:arr)
			{
				System.out.println(x+ "  ");
			}
			System.out.println();
		}
			
	}

}
