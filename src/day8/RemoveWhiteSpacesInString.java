package day8;

public class RemoveWhiteSpacesInString {

	public static void main(String[] args) {
		
		String s="we l co m e";
		System.out.println("Before removing spaces in String: " +s);

		String result=s.replaceAll("\\s", "");
		System.out.println("After semoving spaces in String: " +result);
		
	}

}
