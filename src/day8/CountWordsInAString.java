package day8;

public class CountWordsInAString {

	public static void main(String[] args) {
		
		String s="Bala Gopaiah Rajanala";
		
		String[] words=s.trim().split("\\s");
		System.out.println(words[0]);
		System.out.println(words[1]);
		System.out.println(words[2]);
		
		int count=words.length;
		System.out.println(count);
		
	}

}
