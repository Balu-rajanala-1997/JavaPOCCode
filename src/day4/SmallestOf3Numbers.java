package day4;
// Smallest of three numbers
public class SmallestOf3Numbers {

	public static void main(String[] args) {
		
		int a=15, b=5, c=10;
		
		if(a<b && a<c) {
			System.out.println("a is smallest");
		}else if(b<c && b<a){
			System.out.println("b is smallest");
		}else {
			System.out.println("c is smallest");
		}
		
	}

}
