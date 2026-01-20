package day8;

public class RemoveSpecialCharactersInString {

	public static void main(String[] args) {
		
		String s="wel^^%%*())*come";
		System.out.println("Before removing special characters: " +s);
		
		String result = s.replace("^^%%*())*", "");
		
		System.out.println("After removing special characters: " +result);
	}

}
