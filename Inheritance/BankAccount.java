package pwn3.Encapsulation.Inheritance;

public class BankAccount {
	private String ownerName;
	private double balance;
	public BankAccount(String ownerName, double balance) {
		this.ownerName=ownerName;
		this.balance=balance;
	}
	public double deposit(double amount) {
		 return this.balance+=amount;
		
	}
	public double withdraw(double amount) {
		if(balance>0) {
			this.balance-=amount;
		}
		return this.balance;
	}
	public double getBalance() {
		return balance;
	}
	public String getOwnerName() {
		return ownerName;
	}
	public String toString() {
		return "the name of the user is :" +ownerName+  "the balance in this account is :" +balance+"DA";
	}
	public void setOwnerName(String name) {
		this.ownerName=name;
	}
	public void setBalance(double balance) {
		this.balance=balance;
	}

}
