package day13;

public class AccountMain {

	public static void main(String[] args) {
		
		Account acc=new Account();
		
		acc.setAccno(1234568765);
		acc.setName("Bala Gopaiah");
		acc.setAmount(500000.355);
		
		System.out.println(acc.getAccno());
		System.out.println(acc.getName());
		System.out.println(acc.getAmount());
		
		
	}

}
