package day8;

public class CountOccurrencesOfCharacterInString {

	public static void main(String[] args) {
		
		String s="Bala Gopaiah Rajanala";
		char ch='a';
		int count=0;
		
		for (int i = 0; i < s.length(); i++) {
			if(s.charAt(i) == ch)
			{
				System.out.println(count++);
			}
		}
		System.out.println("After counting the characters:" +count);
		
	}

}
