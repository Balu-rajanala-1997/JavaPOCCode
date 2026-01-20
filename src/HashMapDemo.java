import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public class HashMapDemo {

	public static void main(String[] args) {
		
		// Declaration
		//Map hm=new HashMap();
		HashMap <Integer,String> hm=new HashMap<Integer,String>();
		
		
		// Adding pairs
		hm.put(101, "Balu");
		hm.put(102, "Balu");
		hm.put(103, "Raju");
		hm.put(104, "Chandu");
		hm.put(105, "Vamsi");
		hm.put(106, "Rajesh");
		hm.put(102, "Bala");
		
		System.out.println(hm);  // {101=Balu, 102=Bala, 103=Balu, 104=Balu, 105=Balu, 106=Balu}
		
		
		// Size of hashmap
		System.out.println("Size of hashmap:"+hm.size()); // 6
		
		// remove pair
		hm.remove(102);
		System.out.println("After removing pair:" +hm); // {101=Balu, 103=Balu, 104=Balu, 105=Balu, 106=Balu}
		
		// access value of the key
		System.out.println(hm.get(103));  // 103 is key    // Raju
		
		// get all the keys from hashmap
		System.out.println(hm.keySet()); // [101, 103, 104, 105, 106]
		System.out.println(hm.values()); //  [Balu, Raju, Chandu, Vamsi, Rajesh]
		System.out.println(hm.entrySet()); // [101=Balu, 103=Raju, 104=Chandu, 105=Vamsi, 106=Rajesh]
		
		// Reading data from hashmap
		// using for..each
		
		/*for(int k:hm.keySet())
		{
			System.out.println(k+"   "+hm.get(k));
		}
		*/
		
		
		// Using Iterator
		Iterator<Entry<Integer,String>> it=hm.entrySet().iterator();
		
		while(it.hasNext())
		{
			Entry<Integer,String> entry=it.next();
			System.out.println(entry.getKey()+"    "+entry.getValue());
			
		}
		
		hm.clear();
		System.out.println(hm.isEmpty()); //
		
	}

}
