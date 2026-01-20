package day6;

/*
1. Declare an array 
2. add values into array
3. find size of an array
4. read single value from an array
5. read multiple values from an array
*/

public class SingleDimensionalArray {

	public static void main(String[] args) {
		
		//Step 1
		
		// Approach1: Declaration and adding values into array
		/*int a[] = new int[5];
		
		a[0] = 10;
		a[1] = 20;
		a[2] = 30;
		a[3] = 40;
		a[4] = 50;
		*/
		
		// Approach2: Declaration and assigned data
		int a[]= {10,20,30,40,50,35};
		
		// Step 2: Find size of an array
		//System.out.println("Length is:" + "" + a.length); // returns length(size) of an array 5
		
		// Step 3: read single va;ue from an array
		//System.out.println(a[3] + "\n" ); // 40
		
		// Step 4: read multiple values from an array
		//System.out.println(Arrays.tostring(a));
		/*for (int i = 0; i < a.length; i++) {
			System.out.println(a[i]);
		}
		*/
		
		// enhanced for loop / for..each loop
		for(int x:a)
		{
			System.out.println(x);
		}
		
	}

}
