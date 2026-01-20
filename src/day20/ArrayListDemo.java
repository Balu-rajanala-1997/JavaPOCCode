package day20;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListDemo {

	public static void main(String[] args) {
		
		// Declaration
		ArrayList mylist = new ArrayList();	
		// List mylist=new ArrayList();
		
		// ArrayList <Integer>mylist=new ArrayList<Integer>();
		// ArrayList <String>mylist=new ArrayList<String>();
		
		
		// Adding data into arraylist
		mylist.add(100);
		mylist.add(10.5);
		mylist.add("Bala Gopaiah");
		mylist.add('A');
		mylist.add(true);
		mylist.add(null);
		mylist.add(null);
		
		
		// Size of arraylist
		System.out.println("Size of an arraylist: " +mylist.size());  // 7
		
		
		// Printing arraylist
		System.out.println("Printing data from arraylist: " + mylist); // [100, 10.5, Bala Gopaiah, A, true, null, null]

		
		// Remove element from an arraylist 
		mylist.remove(6); // null  // here 6 is index of element
		System.out.println("After removing: " + mylist); // [100, 10.5, Bala Gopaiah, A, true, null]
		
		
		//Insert element in the arrayllist
		mylist.add(2,"Sameera Rajanala");
		System.out.println("After Inserting: " + mylist);  // [100, 10.5, Sameera Rajanala, Bala Gopaiah, A, true, null]
		
		
		// Modify element in the arraylist (modify/replace/change)
		mylist.set(2, "Riyansh Thejas Rajanala");
		System.out.println("After replacing: " +mylist);  // [100, 10.5, Riyansh Thejas Rajanala, Bala Gopaiah, A, true, null]

		
		// Access specific element from arraylist
		System.out.println(mylist.get(2) + "\n");  // here 2 is index   // Riyansh Thejas Rajanala
		
		
		// Reading all the elements from arraylist
		
		// using normal for loop
		/*for (int i = 0; i < mylist.size(); i++) {
			
			System.out.println(mylist.get(i));
			
		}
		*/
		
		// using for..each loop
		
		/*for(Object x:mylist)
		{
			System.out.println(x);
		}
		*/
		
		// using iterator 
		Iterator <Object> it = mylist.iterator();
		
		while (it.hasNext())  // we can check the element exit or not
		{
			System.out.println(it.next()); // next element is present or not 
		}
		
		
		// Checking arraylist is empty or not
		System.out.println("Is arraylist empty?" +mylist.isEmpty());
		
		
		// remove all the elements from arraylist
		ArrayList mylist2=new ArrayList();
		mylist2.add(true);
		mylist2.add(null);
		
		mylist.removeAll(mylist2);
		System.out.println("After removing multiple elements:" +mylist); // [100, 10.5, Riyansh Thejas Rajanala, Bala Gopaiah, A]
		

		// remove all the elements/clear
		mylist.clear();
		System.out.println("Is arraylist empty?" +mylist.isEmpty());
	
		
	}

}
