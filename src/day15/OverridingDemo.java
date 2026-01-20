package day15;

class Bank
{
	
	double roi() // rate of interest
	{
		return 0;
	}
	
}

class ICICI extends Bank
{
	double roi()  // rate of interest
	{
		return 10.5;
	}
	
}

class SBI extends Bank
{
	double roi()  // rate of interest
	{
		return 11.5;
	}
	
	
}


public class OverridingDemo {

	public static void main(String[] args) {
		
		ICICI ic=new ICICI();
		System.out.println(ic.roi());
		
		
		SBI sb=new SBI();
		System.out.println(sb.roi());
		
		 
		
	}

}
