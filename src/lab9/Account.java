package lab9;

public class Account {
	int id;
	double balance;
	String owner;
	
	public Account(int id, double balance, String owner) {
		this.id = id;
		this.balance = balance;
		this.owner = owner;
	}
	
	public void withdraw(double amount) {
		balance -= amount;
		if (balance < 0) {
			throw new IllegalArgumentException();
		}
	}
	
	public void deposit(double amount) {
		balance += amount;
	}
	
	public void close() {
		System.out.println("Account " + id + " is closed");
	}
	
	public String getDetails() {
		return String.format("Id: %d\nBalance: £%.2f\nOwner: %s\n", id, balance, owner);
	}

}
