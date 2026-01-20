package day17;

public class DataConvertions {

	public static void main(String[] args) {
		// Scenario 1: String ---> int, boolean, bool, char (not possible)
		
		// String ---> int
		// String s="welcome";   // cannot convert to number
		
		/*String s1="10";
		String s2="20";
		
		int sum = Integer.parseInt(s1)+Integer.parseInt(s2);
		System.out.println(sum);
		*/
		
		// String ---> double
		/*String s1="10.5";
		String s2="5.15";
		
		double sum = Double.parseDouble(s1) + Double.parseDouble(s2);
		System.out.println(sum );
		*/
		
		// String ---> boolean
		/*String s="true";
		boolean boolvalu = Boolean.parseBoolean(s);
		System.out.println(boolvalue);
		*/
		
		// String ---> char
		// String s="A"; // cannot convert - not possible
		
		
		// Scenario 2: int, double, bool, char ---> String
		/*int x=100;
		String s=String.valueOf(x);
		
		double d=10.5;
		String s1=String.valueOf(d);
		
		boolean b=true;
		String s2=String.valueOf(b);
		
		char c='A';
		String s3=String.valueOf(c); 
		
		System.out.println(s);
		System.out.println(d);
		System.out.println(b);
		System.out.println(c);
		*/
		
		// Scenario 3: 
		
		// int --- double 
		/*int x=10;
		double d=x;
		System.out.println(d); // 10.0
		*/
		
		// double --- int
		double d=10.5;
		int x=(int)d;
		
		System.out.println(x);  // 10
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
