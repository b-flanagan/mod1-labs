package lab9;

public class Program {

	public static void main(String[] args) {
		Account myAccount = new Account(1, 100, "Brent");
		
		myAccount.withdraw(50);
		System.out.printf(myAccount.getDetails());
		
		try {
			myAccount.withdraw(60);
			System.out.printf(myAccount.getDetails());
		}
		catch(IllegalArgumentException ex){
			System.out.println("Withdraw error: Balance cannot be negative");
		}
		finally {
			myAccount.close();
		}
		
	}

}
