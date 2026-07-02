package pwn3.Encapsulation.Inheritance;

public class TestBankAccount {

	public static void main(String[] args) { 
		
		BankAccount  myaccount=new BankAccount("sintya", 100);
		System.out.println("the name of the account user is : "+myaccount.getOwnerName());
		System.out.println("the balance of the account user is  : "+myaccount.getBalance());
		System.out.println("the balance of the account after the deposit : "+myaccount.deposit(50));
		System.out.println("the balance of the account after the withdraw : "+myaccount.withdraw(100));
		myaccount.setOwnerName("sabrina");
		myaccount.setBalance(500);
		System.out.println(" the information of the account after geter and seter is : "+myaccount.toString());
	
	}

}
